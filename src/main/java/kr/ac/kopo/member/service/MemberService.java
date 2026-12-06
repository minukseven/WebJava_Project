package kr.ac.kopo.member.service;

import java.util.List;

import kr.ac.kopo.member.vo.MemberVO;

public interface MemberService {

	/**
	 * 로그인여부 판단
	 * @param loginVO 사용자가 입력한 id, password
	 * @return 로그인성공시 MemberVO 객체, 로그인 실패시 null
	 */
	MemberVO login(MemberVO loginVO);
	
	boolean isIdUsed(String id);
	
	/**
	 * 전화번호 중복 확인 (회원가입)
	 */
	boolean isPhoneUsed(String phone);
	
	/**
	 * 전화번호 중복 확인 (회원정보 수정, 본인은 제외)
	 */
	boolean isPhoneUsedByOther(String phone, String id);
	
	void join(MemberVO member);
	
	MemberVO getMember(String id);
	
	void modifyMember(MemberVO member);
	
	void withdraw(String id);
	
	List<MemberVO> getMemberList(String searchType, String keyword);
}
