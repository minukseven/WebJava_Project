package kr.ac.kopo.diet.vo;

import java.util.ArrayList;
import java.util.List;

public class MealVO {

	private String mealType;	// 끼니 구분
	private List<DietVO> foods = new ArrayList<>();	// 해당 끼니의 음식 목록
	private int totalCalorie;	// 끼니 칼로리 합계

	public MealVO() {
	}

	public String getMealType() {
		return mealType;
	}

	public void setMealType(String mealType) {
		this.mealType = mealType;
	}

	public List<DietVO> getFoods() {
		return foods;
	}

	public void setFoods(List<DietVO> foods) {
		this.foods = foods;
	}

	public int getTotalCalorie() {
		return totalCalorie;
	}

	public void setTotalCalorie(int totalCalorie) {
		this.totalCalorie = totalCalorie;
	}

	@Override
	public String toString() {
		return "MealVO [mealType=" + mealType + ", foods=" + foods + ", totalCalorie=" + totalCalorie + "]";
	}

}
