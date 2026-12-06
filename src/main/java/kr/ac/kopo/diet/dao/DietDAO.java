package kr.ac.kopo.diet.dao;

import java.util.List;

import kr.ac.kopo.diet.vo.DietVO;

public interface DietDAO {

	void save(DietVO diet);
	
	/**
	 * 식단 기록번호와 회원 아이디로 조회 (본인 기록이 아니면 null)
	 */
	DietVO findByNoAndMember(int no, String memberId);
	
	/**
	 * 날짜별 식단 조회 (등록순)
	 */
	List<DietVO> findByDate(String memberId, String dietDate);
	
	/**
	 * @return 수정된 기록 수 (본인 기록이 아니면 0)
	 */
	int update(DietVO diet);
	
	/**
	 * @return 삭제된 기록 수 (본인 기록이 아니면 0)
	 */
	int delete(int no, String memberId);
}
