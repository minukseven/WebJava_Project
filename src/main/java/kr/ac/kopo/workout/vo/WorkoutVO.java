package kr.ac.kopo.workout.vo;

import java.util.ArrayList;
import java.util.List;

public class WorkoutVO {

	private int no;	// 운동 기록 번호
	private String memberId;	// 기록한 회원 아이디
	private String workoutDate;	// 운동한 날짜 (yyyy-MM-dd)
	private String name;	// 운동 종목명
	private List<WorkoutSetVO> sets = new ArrayList<>();	// 세트 목록

	public WorkoutVO() {
	}

	public int getNo() {
		return no;
	}

	public void setNo(int no) {
		this.no = no;
	}

	public String getMemberId() {
		return memberId;
	}

	public void setMemberId(String memberId) {
		this.memberId = memberId;
	}

	public String getWorkoutDate() {
		return workoutDate;
	}

	public void setWorkoutDate(String workoutDate) {
		this.workoutDate = workoutDate;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public List<WorkoutSetVO> getSets() {
		return sets;
	}

	public void setSets(List<WorkoutSetVO> sets) {
		this.sets = sets;
	}

	@Override
	public String toString() {
		return "WorkoutVO [no=" + no + ", memberId=" + memberId + ", workoutDate=" + workoutDate + ", name=" + name + ", sets=" + sets + "]";
	}

}
