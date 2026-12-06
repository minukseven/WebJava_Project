package kr.ac.kopo.member.dao;

import java.util.List;

import kr.ac.kopo.member.vo.MemberVO;

public interface MemberDAO {

	/**
	 * 아이디, 비밀번호가 일치하는 회원 조회 (로그인)
	 */
	MemberVO findByIdandPassword(MemberVO loginVO);
	
	/**
	 * 아이디로 회원 조회 (비밀번호는 담지 않음)
	 */
	MemberVO findById(String id);
	
	int countById(String id);
	
	int countByPhone(String phone);
	
	/**
	 * 본인을 제외한 다른 회원 중에 같은 전화번호가 있는지 개수 조회
	 */
	int countByPhoneExceptId(String phone, String id);
	
	void save(MemberVO member);
	
	/**
	 * 이름, 이메일, 전화번호 수정. 비밀번호가 입력되어 있으면 비밀번호도 함께 수정
	 */
	void update(MemberVO member);
	
	void delete(String id);
	
	/**
	 * 일반 회원 목록 조회
	 * @param searchType id 또는 name
	 * @param keyword 비어 있으면 전체 조회
	 */
	List<MemberVO> findList(String searchType, String keyword);
}
