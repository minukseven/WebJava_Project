package kr.ac.kopo.workout.vo;

public class WorkoutSetVO {

	private int no;	// 세트 고유번호
	private int workoutNo;	// 소속 운동 종목번호
	private int setNo;	// 세트 번호 (입력 순서대로 1, 2, 3 ...)
	private double weight;	// 무게(kg), 맨몸 운동은 0
	private int reps;	// 횟수

	public WorkoutSetVO() {
	}

	public int getNo() {
		return no;
	}

	public void setNo(int no) {
		this.no = no;
	}

	public int getWorkoutNo() {
		return workoutNo;
	}

	public void setWorkoutNo(int workoutNo) {
		this.workoutNo = workoutNo;
	}

	public int getSetNo() {
		return setNo;
	}

	public void setSetNo(int setNo) {
		this.setNo = setNo;
	}

	public double getWeight() {
		return weight;
	}

	public void setWeight(double weight) {
		this.weight = weight;
	}

	public int getReps() {
		return reps;
	}

	public void setReps(int reps) {
		this.reps = reps;
	}

	@Override
	public String toString() {
		return "WorkoutSetVO [no=" + no + ", workoutNo=" + workoutNo + ", setNo=" + setNo + ", weight=" + weight + ", reps=" + reps + "]";
	}

}
