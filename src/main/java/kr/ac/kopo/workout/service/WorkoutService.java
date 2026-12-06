package kr.ac.kopo.workout.service;

import java.util.List;

import kr.ac.kopo.workout.vo.WorkoutVO;

public interface WorkoutService {

	void addWorkout(WorkoutVO workout);
	
	/**
	 * @return 본인 기록이 아니거나 없으면 null
	 */
	WorkoutVO getWorkout(int no, String memberId);
	
	List<WorkoutVO> getWorkoutListByDate(String memberId, String workoutDate);
	
	/**
	 * 종목명으로 검색 (최신 날짜순)
	 */
	List<WorkoutVO> searchWorkout(String memberId, String keyword);
	
	/**
	 * @return 수정 성공 여부
	 */
	boolean modifyWorkout(WorkoutVO workout);
	
	/**
	 * @return 삭제 성공 여부
	 */
	boolean removeWorkout(int no, String memberId);
	
	/**
	 * 조회된 기록 중 가장 무거운 무게
	 */
	double getMaxWeight(List<WorkoutVO> workoutList);
}
