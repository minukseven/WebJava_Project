package kr.ac.kopo.body.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import kr.ac.kopo.body.vo.BodyVO;
import kr.ac.kopo.util.ConnectionFactory;

/**
 * ORACLE DB에서 t_body 눈바디 CRUD
 */
public class BodyDAOImpl implements BodyDAO {

	// 조회 sql 에서 공통으로 사용하는 select 부분
	private String selectSql() {
		String sql  = "select no, member_id, to_char(body_date, 'YYYY-MM-DD') as body_date, ";
			   sql += "       weight, memo, image_name ";
			   sql += "  from t_body ";
		return sql;
	}
	
	private BodyVO makeVO(ResultSet rs) throws Exception {
		BodyVO body = new BodyVO();
		body.setNo(rs.getInt("no"));
		body.setMemberId(rs.getString("member_id"));
		body.setBodyDate(rs.getString("body_date"));
		body.setWeight(rs.getDouble("weight"));
		body.setMemo(rs.getString("memo"));
		body.setImageName(rs.getString("image_name"));
		return body;
	}
	
	@Override
	public void save(BodyVO body) {
		
		String sql  = "insert into t_body(no, member_id, body_date, weight, memo, image_name) ";
			   sql += " values(seq_t_body_no.nextval, ?, to_date(?, 'YYYY-MM-DD'), ?, ?, ?) ";
		
		try(
				Connection conn = new ConnectionFactory().getConnection();
				PreparedStatement pstmt = conn.prepareStatement(sql);
		) {
			pstmt.setString(1, body.getMemberId());
			pstmt.setString(2, body.getBodyDate());
			pstmt.setDouble(3, body.getWeight());
			pstmt.setString(4, body.getMemo());
			pstmt.setString(5, body.getImageName());
			
			pstmt.executeUpdate();
			
		} catch (Exception e) {
			e.printStackTrace();
			throw new RuntimeException(e);
		}
	}

	@Override
	public BodyVO findByNoAndMember(int no, String memberId) {
		
		String sql  = selectSql();
			   sql += " where no = ? and member_id = ? ";
		
		try(
				Connection conn = new ConnectionFactory().getConnection();
				PreparedStatement pstmt = conn.prepareStatement(sql);
		) {
			pstmt.setInt(1, no);
			pstmt.setString(2, memberId);
			
			ResultSet rs = pstmt.executeQuery();
			if(rs.next()) {
				return makeVO(rs);
			}
			
		} catch (Exception e) {
			e.printStackTrace();
			throw new RuntimeException(e);
		}
		
		return null;
	}

	@Override
	public BodyVO findByDate(String memberId, String bodyDate) {
		
		String sql  = selectSql();
			   sql += " where member_id = ? and body_date = to_date(?, 'YYYY-MM-DD') ";
		
		try(
				Connection conn = new ConnectionFactory().getConnection();
				PreparedStatement pstmt = conn.prepareStatement(sql);
		) {
			pstmt.setString(1, memberId);
			pstmt.setString(2, bodyDate);
			
			ResultSet rs = pstmt.executeQuery();
			if(rs.next()) {
				return makeVO(rs);
			}
			
		} catch (Exception e) {
			e.printStackTrace();
			throw new RuntimeException(e);
		}
		
		return null;
	}

	@Override
	public List<BodyVO> findAll(String memberId) {
		
		List<BodyVO> bodyList = new ArrayList<>();
		
		String sql  = selectSql();
			   sql += " where member_id = ? ";
			   sql += " order by body_date desc ";
		
		try(
				Connection conn = new ConnectionFactory().getConnection();
				PreparedStatement pstmt = conn.prepareStatement(sql);
		) {
			pstmt.setString(1, memberId);
			
			ResultSet rs = pstmt.executeQuery();
			while(rs.next()) {
				bodyList.add(makeVO(rs));
			}
			
		} catch (Exception e) {
			e.printStackTrace();
			throw new RuntimeException(e);
		}
		
		return bodyList;
	}

	@Override
	public int update(BodyVO body) {
		
		String sql  = "update t_body ";
			   sql += "   set weight = ?, memo = ?, image_name = ? ";
			   sql += " where no = ? and member_id = ? ";
		
		try(
				Connection conn = new ConnectionFactory().getConnection();
				PreparedStatement pstmt = conn.prepareStatement(sql);
		) {
			pstmt.setDouble(1, body.getWeight());
			pstmt.setString(2, body.getMemo());
			pstmt.setString(3, body.getImageName());
			pstmt.setInt(4, body.getNo());
			pstmt.setString(5, body.getMemberId());
			
			return pstmt.executeUpdate();
			
		} catch (Exception e) {
			e.printStackTrace();
			throw new RuntimeException(e);
		}
	}

	@Override
	public int delete(int no, String memberId) {
		
		String sql = "delete from t_body where no = ? and member_id = ? ";
		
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
