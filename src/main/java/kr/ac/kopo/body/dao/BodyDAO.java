package kr.ac.kopo.body.dao;

import java.util.List;

import kr.ac.kopo.body.vo.BodyVO;

public interface BodyDAO {

	void save(BodyVO body);
	
	/**
	 * 눈바디 기록번호와 회원 아이디로 조회 (본인 기록이 아니면 null)
	 */
	BodyVO findByNoAndMember(int no, String memberId);
	
	/**
	 * 날짜로 조회 (하루 한 건만 등록 가능)
	 */
	BodyVO findByDate(String memberId, String bodyDate);
	
	/**
	 * 본인의 전체 눈바디 목록 (최신 날짜순)
	 */
	List<BodyVO> findAll(String memberId);
	
	/**
	 * 체중, 메모, 이미지 수정 (등록한 날짜는 바꾸지 않음)
	 * @return 수정된 기록 수 (본인 기록이 아니면 0)
	 */
	int update(BodyVO body);
	
	/**
	 * @return 삭제된 기록 수 (본인 기록이 아니면 0)
	 */
	int delete(int no, String memberId);
}
