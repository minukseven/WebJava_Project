package kr.ac.kopo.diary.vo;

public class CalendarDayVO {

	private int day;	// 일(1~31), 빈 칸이면 0
	private String date;	// yyyy-MM-dd
	private boolean today;	// 오늘 여부
	private boolean workout;	// 운동 기록 있음
	private boolean diet;	// 식단 기록 있음
	private boolean body;	// 눈바디 기록 있음
	private int totalCalorie;	// 그날 총 섭취 칼로리

	public CalendarDayVO() {
	}

	public int getDay() {
		return day;
	}

	public void setDay(int day) {
		this.day = day;
	}

	public String getDate() {
		return date;
	}

	public void setDate(String date) {
		this.date = date;
	}

	public boolean isToday() {
		return today;
	}

	public void setToday(boolean today) {
		this.today = today;
	}

	public boolean isWorkout() {
		return workout;
	}

	public void setWorkout(boolean workout) {
		this.workout = workout;
	}

	public boolean isDiet() {
		return diet;
	}

	public void setDiet(boolean diet) {
		this.diet = diet;
	}

	public boolean isBody() {
		return body;
	}

	public void setBody(boolean body) {
		this.body = body;
	}

	public int getTotalCalorie() {
		return totalCalorie;
	}

	public void setTotalCalorie(int totalCalorie) {
		this.totalCalorie = totalCalorie;
	}

	@Override
	public String toString() {
		return "CalendarDayVO [day=" + day + ", date=" + date + ", today=" + today + ", workout=" + workout + ", diet=" + diet + ", body=" + body + ", totalCalorie=" + totalCalorie + "]";
	}

}
