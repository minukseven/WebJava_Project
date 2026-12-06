package kr.ac.kopo.workout.dao;

import java.util.List;

import kr.ac.kopo.workout.vo.WorkoutVO;

public interface WorkoutDAO {

	/**
	 * 운동 종목과 세트 저장
	 */
	void save(WorkoutVO workout);
	
	/**
	 * 운동 기록번호와 회원 아이디로 조회 (본인 기록이 아니면 null)
	 */
	WorkoutVO findByNoAndMember(int no, String memberId);
	
	/**
	 * 날짜별 운동 기록 조회
	 */
	List<WorkoutVO> findByDate(String memberId, String workoutDate);
	
	/**
	 * 종목명에 검색어가 포함된 기록 조회 (최신 날짜순)
	 */
	List<WorkoutVO> findByKeyword(String memberId, String keyword);
	
	/**
	 * 종목명, 세트 수정 (세트는 지우고 다시 저장)
	 * @return 수정된 기록 수 (본인 기록이 아니면 0)
	 */
	int update(WorkoutVO workout);
	
	/**
	 * @return 삭제된 기록 수 (본인 기록이 아니면 0)
	 */
	int delete(int no, String memberId);
}
