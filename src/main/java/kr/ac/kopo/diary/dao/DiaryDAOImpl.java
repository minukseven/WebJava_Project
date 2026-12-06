package kr.ac.kopo.diary.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import kr.ac.kopo.diary.vo.CalendarDayVO;
import kr.ac.kopo.util.ConnectionFactory;

/**
 * ORACLE DB에서 운동(t_workout), 식단(t_diet), 눈바디(t_body) 테이블을 함께 조회
 */
public class DiaryDAOImpl implements DiaryDAO {

	@Override
	public List<CalendarDayVO> findMonthMarks(String memberId, String startDate, String nextDate) {
		
		List<CalendarDayVO> markList = new ArrayList<>();
		
		// 세 테이블에서 '일(day)'을 뽑아서 합친 뒤 날짜별로 묶는다
		String sql  = "select d, sum(w) as w, sum(f) as f, sum(b) as b, sum(cal) as cal ";
			   sql += "  from ( ";
			   sql += "        select to_number(to_char(workout_date, 'DD')) as d, 1 as w, 0 as f, 0 as b, 0 as cal ";
			   sql += "          from t_workout ";
			   sql += "         where member_id = ? ";
			   sql += "           and workout_date >= to_date(?, 'YYYY-MM-DD') and workout_date < to_date(?, 'YYYY-MM-DD') ";
			   sql += "        union all ";
			   sql += "        select to_number(to_char(diet_date, 'DD')), 0, 1, 0, calorie ";
			   sql += "          from t_diet ";
			   sql += "         where member_id = ? ";
			   sql += "           and diet_date >= to_date(?, 'YYYY-MM-DD') and diet_date < to_date(?, 'YYYY-MM-DD') ";
			   sql += "        union all ";
			   sql += "        select to_number(to_char(body_date, 'DD')), 0, 0, 1, 0 ";
			   sql += "          from t_body ";
			   sql += "         where member_id = ? ";
			   sql += "           and body_date >= to_date(?, 'YYYY-MM-DD') and body_date < to_date(?, 'YYYY-MM-DD') ";
			   sql += "       ) ";
			   sql += " group by d ";
			   sql += " order by d ";
		
		try(
				Connection conn = new ConnectionFactory().getConnection();
				PreparedStatement pstmt = conn.prepareStatement(sql);
		) {
			pstmt.setString(1, memberId);
			pstmt.setString(2, startDate);
			pstmt.setString(3, nextDate);
			pstmt.setString(4, memberId);
			pstmt.setString(5, startDate);
			pstmt.setString(6, nextDate);
			pstmt.setString(7, memberId);
			pstmt.setString(8, startDate);
			pstmt.setString(9, nextDate);
			
			ResultSet rs = pstmt.executeQuery();
			while(rs.next()) {
				CalendarDayVO mark = new CalendarDayVO();
				mark.setDay(rs.getInt("d"));
				mark.setWorkout(rs.getInt("w") > 0);
				mark.setDiet(rs.getInt("f") > 0);
				mark.setBody(rs.getInt("b") > 0);
				mark.setTotalCalorie(rs.getInt("cal"));
				
				markList.add(mark);
			}
			
		} catch (Exception e) {
			e.printStackTrace();
			throw new RuntimeException(e);
		}
		
		return markList;
	}

}
