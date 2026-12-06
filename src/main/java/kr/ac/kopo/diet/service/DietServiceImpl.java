package kr.ac.kopo.diet.service;

import java.util.ArrayList;
import java.util.List;

import kr.ac.kopo.diet.dao.DietDAO;
import kr.ac.kopo.diet.dao.DietDAOImpl;
import kr.ac.kopo.diet.vo.DietVO;
import kr.ac.kopo.diet.vo.MealVO;

public class DietServiceImpl implements DietService {

	private DietDAO dietDao;
	
	public DietServiceImpl() {
		dietDao = new DietDAOImpl();
	}

	@Override
	public void addDiet(DietVO diet) {
		dietDao.save(diet);
	}

	@Override
	public DietVO getDiet(int no, String memberId) {
		return dietDao.findByNoAndMember(no, memberId);
	}

	@Override
	public List<DietVO> getDietListByDate(String memberId, String dietDate) {
		return dietDao.findByDate(memberId, dietDate);
	}

	@Override
	public boolean modifyDiet(DietVO diet) {
		int count = dietDao.update(diet);
		return count > 0;
	}

	@Override
	public boolean removeDiet(int no, String memberId) {
		int count = dietDao.delete(no, memberId);
		return count > 0;
	}

	@Override
	public List<MealVO> makeMealList(List<DietVO> dietList) {
		
		String[] mealTypes = {"아침", "점심", "저녁", "간식"};
		
		List<MealVO> mealList = new ArrayList<>();
		for(String mealType : mealTypes) {
			
			MealVO meal = new MealVO();
			meal.setMealType(mealType);
			
			int total = 0;
			for(DietVO diet : dietList) {
				if(mealType.equals(diet.getMealType())) {
					meal.getFoods().add(diet);
					total += diet.getCalorie();
				}
			}
			meal.setTotalCalorie(total);
			
			mealList.add(meal);
		}
		
		return mealList;
	}

	@Override
	public int getTotalCalorie(List<MealVO> mealList) {
		
		int total = 0;
		for(MealVO meal : mealList) {
			total += meal.getTotalCalorie();
		}
		return total;
	}

}
