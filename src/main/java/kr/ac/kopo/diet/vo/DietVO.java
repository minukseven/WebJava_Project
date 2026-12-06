package kr.ac.kopo.diet.vo;

public class DietVO {

	private int no;	// 식단 기록 번호
	private String memberId;	// 기록한 회원 아이디
	private String dietDate;	// 식사한 날짜 (yyyy-MM-dd)
	private String mealType;	// 아침, 점심, 저녁, 간식
	private String foodName;	// 음식명
	private int calorie;	// 칼로리(kcal)
	private String imageName;	// 식단 사진 파일명 (없으면 빈 값)

	public DietVO() {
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

	public String getDietDate() {
		return dietDate;
	}

	public void setDietDate(String dietDate) {
		this.dietDate = dietDate;
	}

	public String getMealType() {
		return mealType;
	}

	public void setMealType(String mealType) {
		this.mealType = mealType;
	}

	public String getFoodName() {
		return foodName;
	}

	public void setFoodName(String foodName) {
		this.foodName = foodName;
	}

	public int getCalorie() {
		return calorie;
	}

	public void setCalorie(int calorie) {
		this.calorie = calorie;
	}

	public String getImageName() {
		return imageName;
	}

	public void setImageName(String imageName) {
		this.imageName = imageName;
	}

	@Override
	public String toString() {
		return "DietVO [no=" + no + ", memberId=" + memberId + ", dietDate=" + dietDate + ", mealType=" + mealType + ", foodName=" + foodName + ", calorie=" + calorie + ", imageName=" + imageName + "]";
	}

}
