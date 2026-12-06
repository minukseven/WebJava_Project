package kr.ac.kopo.diet.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import kr.ac.kopo.diet.vo.DietVO;
import kr.ac.kopo.util.ConnectionFactory;

/**
 * ORACLE DB에서 t_diet 식단 CRUD
 */
public class DietDAOImpl implements DietDAO {

	// 조회 sql 에서 공통으로 사용하는 select 부분
	private String selectSql() {
		String sql  = "select no, member_id, to_char(diet_date, 'YYYY-MM-DD') as diet_date, ";
			   sql += "       meal_type, food_name, calorie, image_name ";
			   sql += "  from t_diet ";
		return sql;
	}
	
	private DietVO makeVO(ResultSet rs) throws Exception {
		DietVO diet = new DietVO();
		diet.setNo(rs.getInt("no"));
		diet.setMemberId(rs.getString("member_id"));
		diet.setDietDate(rs.getString("diet_date"));
		diet.setMealType(rs.getString("meal_type"));
		diet.setFoodName(rs.getString("food_name"));
		diet.setCalorie(rs.getInt("calorie"));
		diet.setImageName(rs.getString("image_name"));
		return diet;
	}
	
	@Override
	public void save(DietVO diet) {
		
		String sql  = "insert into t_diet(no, member_id, diet_date, meal_type, food_name, calorie, image_name) ";
			   sql += " values(seq_t_diet_no.nextval, ?, to_date(?, 'YYYY-MM-DD'), ?, ?, ?, ?) ";
		
		try(
				Connection conn = new ConnectionFactory().getConnection();
				PreparedStatement pstmt = conn.prepareStatement(sql);
		) {
			pstmt.setString(1, diet.getMemberId());
			pstmt.setString(2, diet.getDietDate());
			pstmt.setString(3, diet.getMealType());
			pstmt.setString(4, diet.getFoodName());
			pstmt.setInt(5, diet.getCalorie());
			pstmt.setString(6, diet.getImageName());
			
			pstmt.executeUpdate();
			
		} catch (Exception e) {
			e.printStackTrace();
			throw new RuntimeException(e);
		}
	}

	@Override
	public DietVO findByNoAndMember(int no, String memberId) {
		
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
	public List<DietVO> findByDate(String memberId, String dietDate) {
		
		List<DietVO> dietList = new ArrayList<>();
		
		String sql  = selectSql();
			   sql += " where member_id = ? and diet_date = to_date(?, 'YYYY-MM-DD') ";
			   sql += " order by no ";
		
		try(
				Connection conn = new ConnectionFactory().getConnection();
				PreparedStatement pstmt = conn.prepareStatement(sql);
		) {
			pstmt.setString(1, memberId);
			pstmt.setString(2, dietDate);
			
			ResultSet rs = pstmt.executeQuery();
			while(rs.next()) {
				dietList.add(makeVO(rs));
			}
			
		} catch (Exception e) {
			e.printStackTrace();
			throw new RuntimeException(e);
		}
		
		return dietList;
	}

	@Override
	public int update(DietVO diet) {
		
		String sql  = "update t_diet ";
			   sql += "   set meal_type = ?, food_name = ?, calorie = ?, image_name = ? ";
			   sql += " where no = ? and member_id = ? ";
		
		try(
				Connection conn = new ConnectionFactory().getConnection();
				PreparedStatement pstmt = conn.prepareStatement(sql);
		) {
			pstmt.setString(1, diet.getMealType());
			pstmt.setString(2, diet.getFoodName());
			pstmt.setInt(3, diet.getCalorie());
			pstmt.setString(4, diet.getImageName());
			pstmt.setInt(5, diet.getNo());
			pstmt.setString(6, diet.getMemberId());
			
			return pstmt.executeUpdate();
			
		} catch (Exception e) {
			e.printStackTrace();
			throw new RuntimeException(e);
		}
	}

	@Override
	public int delete(int no, String memberId) {
		
		String sql = "delete from t_diet where no = ? and member_id = ? ";
		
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
