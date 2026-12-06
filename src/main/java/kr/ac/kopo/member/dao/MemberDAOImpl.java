package kr.ac.kopo.member.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import kr.ac.kopo.member.vo.MemberVO;
import kr.ac.kopo.util.ConnectionFactory;
import kr.ac.kopo.util.ValidationUtil;

/**
 * ORACLE DB에서 t_member 회원 CRUD
 */
public class MemberDAOImpl implements MemberDAO {

	@Override
	public MemberVO findByIdandPassword(MemberVO loginVO) {
		
		String sql  = "select id, name, email, phone, type ";
			   sql += "  from t_member ";
			   sql += " where id = ? and password = ? ";
		
		try(
				Connection conn = new ConnectionFactory().getConnection();
				PreparedStatement pstmt = conn.prepareStatement(sql);
		) {
			pstmt.setString(1, loginVO.getId());
			pstmt.setString(2, loginVO.getPassword());
			
			ResultSet rs = pstmt.executeQuery();
			if(rs.next()) {
				MemberVO member = new MemberVO();
				member.setId(rs.getString("id"));
				member.setName(rs.getString("name"));
				member.setEmail(rs.getString("email"));
				member.setPhone(rs.getString("phone"));
				member.setType(rs.getString("type"));
				return member;
			}
			
		} catch (Exception e) {
			e.printStackTrace();
			throw new RuntimeException(e);
		}
		
		return null;
	}

	@Override
	public MemberVO findById(String id) {
		
		String sql  = "select id, name, email, phone, type, to_char(reg_date, 'YYYY-MM-DD') as reg_date ";
			   sql += "  from t_member ";
			   sql += " where id = ? ";
		
		try(
				Connection conn = new ConnectionFactory().getConnection();
				PreparedStatement pstmt = conn.prepareStatement(sql);
		) {
			pstmt.setString(1, id);
			
			ResultSet rs = pstmt.executeQuery();
			if(rs.next()) {
				MemberVO member = new MemberVO();
				member.setId(rs.getString("id"));
				member.setName(rs.getString("name"));
				member.setEmail(rs.getString("email"));
				member.setPhone(rs.getString("phone"));
				member.setType(rs.getString("type"));
				member.setRegDate(rs.getString("reg_date"));
				return member;
			}
			
		} catch (Exception e) {
			e.printStackTrace();
			throw new RuntimeException(e);
		}
		
		return null;
	}

	@Override
	public int countById(String id) {
		
		String sql = "select count(*) from t_member where id = ? ";
		
		try(
				Connection conn = new ConnectionFactory().getConnection();
				PreparedStatement pstmt = conn.prepareStatement(sql);
		) {
			pstmt.setString(1, id);
			
			ResultSet rs = pstmt.executeQuery();
			if(rs.next()) {
				return rs.getInt(1);
			}
			
		} catch (Exception e) {
			e.printStackTrace();
			throw new RuntimeException(e);
		}
		
		return 0;
	}

	@Override
	public int countByPhone(String phone) {
		
		String sql = "select count(*) from t_member where phone = ? ";
		
		try(
				Connection conn = new ConnectionFactory().getConnection();
				PreparedStatement pstmt = conn.prepareStatement(sql);
		) {
			pstmt.setString(1, phone);
			
			ResultSet rs = pstmt.executeQuery();
			if(rs.next()) {
				return rs.getInt(1);
			}
			
		} catch (Exception e) {
			e.printStackTrace();
			throw new RuntimeException(e);
		}
		
		return 0;
	}

	@Override
	public int countByPhoneExceptId(String phone, String id) {
		
		String sql = "select count(*) from t_member where phone = ? and id <> ? ";
		
		try(
				Connection conn = new ConnectionFactory().getConnection();
				PreparedStatement pstmt = conn.prepareStatement(sql);
		) {
			pstmt.setString(1, phone);
			pstmt.setString(2, id);
			
			ResultSet rs = pstmt.executeQuery();
			if(rs.next()) {
				return rs.getInt(1);
			}
			
		} catch (Exception e) {
			e.printStackTrace();
			throw new RuntimeException(e);
		}
		
		return 0;
	}

	@Override
	public void save(MemberVO member) {
		
		// 회원가입으로 만들어지는 계정은 항상 일반 회원(U)
		String sql  = "insert into t_member(id, password, name, email, phone, type) ";
			   sql += " values(?, ?, ?, ?, ?, 'U') ";
		
		try(
				Connection conn = new ConnectionFactory().getConnection();
				PreparedStatement pstmt = conn.prepareStatement(sql);
		) {
			pstmt.setString(1, member.getId());
			pstmt.setString(2, member.getPassword());
			pstmt.setString(3, member.getName());
			pstmt.setString(4, member.getEmail());
			// 전화번호를 입력하지 않으면 null 이 저장된다 (선택 항목)
			pstmt.setString(5, member.getPhone());
			
			pstmt.executeUpdate();
			
		} catch (Exception e) {
			e.printStackTrace();
			throw new RuntimeException(e);
		}
	}

	@Override
	public void update(MemberVO member) {
		
		String sql = "";
		boolean changePassword = !ValidationUtil.isEmpty(member.getPassword());
		
		if(changePassword) {
			sql  = "update t_member ";
			sql += "   set password = ?, name = ?, email = ?, phone = ? ";
			sql += " where id = ? ";
		} else {
			sql  = "update t_member ";
			sql += "   set name = ?, email = ?, phone = ? ";
			sql += " where id = ? ";
		}
		
		try(
				Connection conn = new ConnectionFactory().getConnection();
				PreparedStatement pstmt = conn.prepareStatement(sql);
		) {
			if(changePassword) {
				pstmt.setString(1, member.getPassword());
				pstmt.setString(2, member.getName());
				pstmt.setString(3, member.getEmail());
				pstmt.setString(4, member.getPhone());
				pstmt.setString(5, member.getId());
			} else {
				pstmt.setString(1, member.getName());
				pstmt.setString(2, member.getEmail());
				pstmt.setString(3, member.getPhone());
				pstmt.setString(4, member.getId());
			}
			
			pstmt.executeUpdate();
			
		} catch (Exception e) {
			e.printStackTrace();
			throw new RuntimeException(e);
		}
	}

	@Override
	public void delete(String id) {
		
		// 운동, 식단, 눈바디 기록은 외래키(on delete cascade)로 함께 삭제된다
		String sql = "delete from t_member where id = ? ";
		
		try(
				Connection conn = new ConnectionFactory().getConnection();
				PreparedStatement pstmt = conn.prepareStatement(sql);
		) {
			pstmt.setString(1, id);
			
			pstmt.executeUpdate();
			
		} catch (Exception e) {
			e.printStackTrace();
			throw new RuntimeException(e);
		}
	}

	@Override
	public List<MemberVO> findList(String searchType, String keyword) {
		
		List<MemberVO> memberList = new ArrayList<>();
		
		boolean hasKeyword = !ValidationUtil.isEmpty(keyword);
		
		String sql  = "select id, name, email, phone, type ";
			   sql += "  from t_member ";
			   sql += " where type = 'U' ";
		if(hasKeyword) {
			// 검색 기준은 두 가지 중 하나만 허용 (그 밖의 값은 아이디로 처리)
			if("name".equals(searchType)) {
				sql += " and name like '%' || ? || '%' ";
			} else {
				sql += " and id like '%' || ? || '%' ";
			}
		}
		sql += " order by id ";
		
		try(
				Connection conn = new ConnectionFactory().getConnection();
				PreparedStatement pstmt = conn.prepareStatement(sql);
		) {
			if(hasKeyword) {
				pstmt.setString(1, keyword.trim());
			}
			
			ResultSet rs = pstmt.executeQuery();
			while(rs.next()) {
				MemberVO member = new MemberVO();
				member.setId(rs.getString("id"));
				member.setName(rs.getString("name"));
				member.setEmail(rs.getString("email"));
				member.setPhone(rs.getString("phone"));
				member.setType(rs.getString("type"));
				
				memberList.add(member);
			}
			
		} catch (Exception e) {
			e.printStackTrace();
			throw new RuntimeException(e);
		}
		
		return memberList;
	}

}
