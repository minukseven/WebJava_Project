package kr.ac.kopo.diary.vo;

import java.util.ArrayList;
import java.util.List;
import kr.ac.kopo.workout.vo.WorkoutVO;
import kr.ac.kopo.diet.vo.MealVO;
import kr.ac.kopo.body.vo.BodyVO;

public class DailyVO {

	private String date;	// 조회한 날짜 (yyyy-MM-dd)
	private List<WorkoutVO> workouts = new ArrayList<>();	// 운동 기록
	private List<MealVO> meals = new ArrayList<>();	// 끼니별 식단 기록 (아침, 점심, 저녁, 간식 순서)
	private boolean dietExists;	// 식단 기록 있음
	private int totalCalorie;	// 총 섭취 칼로리
	private BodyVO body;	// 눈바디 기록 (없으면 null)

	public DailyVO() {
	}

	public String getDate() {
		return date;
	}

	public void setDate(String date) {
		this.date = date;
	}

	public List<WorkoutVO> getWorkouts() {
		return workouts;
	}

	public void setWorkouts(List<WorkoutVO> workouts) {
		this.workouts = workouts;
	}

	public List<MealVO> getMeals() {
		return meals;
	}

	public void setMeals(List<MealVO> meals) {
		this.meals = meals;
	}

	public boolean isDietExists() {
		return dietExists;
	}

	public void setDietExists(boolean dietExists) {
		this.dietExists = dietExists;
	}

	public int getTotalCalorie() {
		return totalCalorie;
	}

	public void setTotalCalorie(int totalCalorie) {
		this.totalCalorie = totalCalorie;
	}

	public BodyVO getBody() {
		return body;
	}

	public void setBody(BodyVO body) {
		this.body = body;
	}

	@Override
	public String toString() {
		return "DailyVO [date=" + date + ", workouts=" + workouts + ", meals=" + meals + ", dietExists=" + dietExists + ", totalCalorie=" + totalCalorie + ", body=" + body + "]";
	}

}
