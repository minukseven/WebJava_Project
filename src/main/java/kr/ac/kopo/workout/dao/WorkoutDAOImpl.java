package kr.ac.kopo.workout.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import kr.ac.kopo.util.ConnectionFactory;
import kr.ac.kopo.workout.vo.WorkoutSetVO;
import kr.ac.kopo.workout.vo.WorkoutVO;

/**
 * ORACLE DB에서 t_workout(운동 종목), t_workout_set(세트) CRUD
 */
public class WorkoutDAOImpl implements WorkoutDAO {

	// 조회 sql 에서 공통으로 사용하는 select 부분
	private String selectSql() {
		String sql  = "select w.no as w_no, w.member_id, to_char(w.workout_date, 'YYYY-MM-DD') as workout_date, w.name, ";
			   sql += "       s.no as s_no, s.set_no, s.weight, s.reps ";
			   sql += "  from t_workout w, t_workout_set s ";
			   sql += " where w.no = s.workout_no ";
		return sql;
	}
	
	// 종목 + 세트가 한 줄씩 조회된 결과를 종목별로 묶어서 리스트로 만든다
	private List<WorkoutVO> makeList(ResultSet rs) throws Exception {
		
		List<WorkoutVO> workoutList = new ArrayList<>();
		WorkoutVO current = null;
		
		while(rs.next()) {
			int workoutNo = rs.getInt("w_no");
			
			// 새로운 종목이 시작되면 WorkoutVO 를 새로 만든다
			if(current == null || current.getNo() != workoutNo) {
				current = new WorkoutVO();
				current.setNo(workoutNo);
				current.setMemberId(rs.getString("member_id"));
				current.setWorkoutDate(rs.getString("workout_date"));
				current.setName(rs.getString("name"));
				
				workoutList.add(current);
			}
			
			WorkoutSetVO set = new WorkoutSetVO();
			set.setNo(rs.getInt("s_no"));
			set.setWorkoutNo(workoutNo);
			set.setSetNo(rs.getInt("set_no"));
			set.setWeight(rs.getDouble("weight"));
			set.setReps(rs.getInt("reps"));
			
			current.getSets().add(set);
		}
		
		return workoutList;
	}
	
	// 세트 저장 (종목 저장 / 수정에서 같이 사용)
	private void saveSets(Connection conn, int workoutNo, List<WorkoutSetVO> sets) throws Exception {
		
		String sql  = "insert into t_workout_set(no, workout_no, set_no, weight, reps) ";
			   sql += " values(seq_t_workout_set_no.nextval, ?, ?, ?, ?) ";
		
		try(PreparedStatement pstmt = conn.prepareStatement(sql)) {
			for(WorkoutSetVO set : sets) {
				pstmt.setInt(1, workoutNo);
				pstmt.setInt(2, set.getSetNo());
				pstmt.setDouble(3, set.getWeight());
				pstmt.setInt(4, set.getReps());
				
				pstmt.executeUpdate();
			}
		}
	}
	
	@Override
	public void save(WorkoutVO workout) {
		
		try(Connection conn = new ConnectionFactory().getConnection()) {
			
			// 1. 새 종목번호를 먼저 받아 둔다
			int workoutNo = 0;
			String seqSql = "select seq_t_workout_no.nextval from dual ";
			try(PreparedStatement pstmt = conn.prepareStatement(seqSql)) {
				ResultSet rs = pstmt.executeQuery();
				if(rs.next()) {
					workoutNo = rs.getInt(1);
				}
			}
			
			// 2. 종목 저장
			String sql  = "insert into t_workout(no, member_id, workout_date, name) ";
				   sql += " values(?, ?, to_date(?, 'YYYY-MM-DD'), ?) ";
			try(PreparedStatement pstmt = conn.prepareStatement(sql)) {
				pstmt.setInt(1, workoutNo);
				pstmt.setString(2, workout.getMemberId());
				pstmt.setString(3, workout.getWorkoutDate());
				pstmt.setString(4, workout.getName());
				
				pstmt.executeUpdate();
			}
			
			// 3. 세트 저장
			saveSets(conn, workoutNo, workout.getSets());
			
		} catch (Exception e) {
			e.printStackTrace();
			throw new RuntimeException(e);
		}
	}

	@Override
	public WorkoutVO findByNoAndMember(int no, String memberId) {
		
		String sql  = selectSql();
			   sql += "   and w.no = ? and w.member_id = ? ";
			   sql += " order by s.set_no ";
		
		try(
				Connection conn = new ConnectionFactory().getConnection();
				PreparedStatement pstmt = conn.prepareStatement(sql);
		) {
			pstmt.setInt(1, no);
			pstmt.setString(2, memberId);
			
			ResultSet rs = pstmt.executeQuery();
			List<WorkoutVO> workoutList = makeList(rs);
			if(workoutList.size() > 0) {
				return workoutList.get(0);
			}
			
		} catch (Exception e) {
			e.printStackTrace();
			throw new RuntimeException(e);
		}
		
		return null;
	}

	@Override
	public List<WorkoutVO> findByDate(String memberId, String workoutDate) {
		
		String sql  = selectSql();
			   sql += "   and w.member_id = ? and w.workout_date = to_date(?, 'YYYY-MM-DD') ";
			   sql += " order by w.no, s.set_no ";
		
		try(
				Connection conn = new ConnectionFactory().getConnection();
				PreparedStatement pstmt = conn.prepareStatement(sql);
		) {
			pstmt.setString(1, memberId);
			pstmt.setString(2, workoutDate);
			
			ResultSet rs = pstmt.executeQuery();
			return makeList(rs);
			
		} catch (Exception e) {
			e.printStackTrace();
			throw new RuntimeException(e);
		}
	}

	@Override
	public List<WorkoutVO> findByKeyword(String memberId, String keyword) {
		
		String sql  = selectSql();
			   sql += "   and w.member_id = ? and w.name like '%' || ? || '%' ";
			   sql += " order by w.workout_date desc, w.no desc, s.set_no ";
		
		try(
				Connection conn = new ConnectionFactory().getConnection();
				PreparedStatement pstmt = conn.prepareStatement(sql);
		) {
			pstmt.setString(1, memberId);
			pstmt.setString(2, keyword);
			
			ResultSet rs = pstmt.executeQuery();
			return makeList(rs);
			
		} catch (Exception e) {
			e.printStackTrace();
			throw new RuntimeException(e);
		}
	}

	@Override
	public int update(WorkoutVO workout) {
		
		try(Connection conn = new ConnectionFactory().getConnection()) {
			
			// 1. 종목명 수정 (본인 기록만)
			int count = 0;
			String sql  = "update t_workout set name = ? ";
				   sql += " where no = ? and member_id = ? ";
			try(PreparedStatement pstmt = conn.prepareStatement(sql)) {
				pstmt.setString(1, workout.getName());
				pstmt.setInt(2, workout.getNo());
				pstmt.setString(3, workout.getMemberId());
				
				count = pstmt.executeUpdate();
			}
			
			if(count == 0) {
				return 0;
			}
			
			// 2. 기존 세트를 지우고
			String deleteSql = "delete from t_workout_set where workout_no = ? ";
			try(PreparedStatement pstmt = conn.prepareStatement(deleteSql)) {
				pstmt.setInt(1, workout.getNo());
				
				pstmt.executeUpdate();
			}
			
			// 3. 수정한 세트를 순서대로 다시 저장
			saveSets(conn, workout.getNo(), workout.getSets());
			
			return count;
			
		} catch (Exception e) {
			e.printStackTrace();
			throw new RuntimeException(e);
		}
	}

	@Override
	public int delete(int no, String memberId) {
		
		// 세트는 외래키(on delete cascade)로 함께 삭제된다
		String sql = "delete from t_workout where no = ? and member_id = ? ";
		
		try(
				Connection conn = new ConnectionFactory().getConnection();
				PreparedStatement pstmt = conn.prepareStatement(sql);
		) {
			pstmt.setInt(1, no);
			pstmt.setString(2, memberId);
			
			return pstmt.executeUpdate();
			
		} catch (Exception e) {
			e.printStackTrace();
			throw new RuntimeException(e);
		}
	}

}
