package kr.ac.kopo.diet.service;

import java.util.List;

import kr.ac.kopo.diet.vo.DietVO;
import kr.ac.kopo.diet.vo.MealVO;

public interface DietService {

	void addDiet(DietVO diet);
	
	/**
	 * @return 본인 기록이 아니거나 없으면 null
	 */
	DietVO getDiet(int no, String memberId);
	
	List<DietVO> getDietListByDate(String memberId, String dietDate);
	
	boolean modifyDiet(DietVO diet);
	
	boolean removeDiet(int no, String memberId);
	
	/**
	 * 식단을 아침, 점심, 저녁, 간식 순서로 묶고 끼니별 칼로리를 합산
	 */
	List<MealVO> makeMealList(List<DietVO> dietList);
	
	/**
	 * 하루 총 섭취 칼로리 (끼니별 합계를 더한 값)
	 */
	int getTotalCalorie(List<MealVO> mealList);
}
