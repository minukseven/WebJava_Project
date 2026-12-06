package kr.ac.kopo.controller;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import kr.ac.kopo.diet.service.DietService;
import kr.ac.kopo.diet.service.DietServiceImpl;
import kr.ac.kopo.diet.vo.DietVO;
import kr.ac.kopo.member.vo.MemberVO;
import kr.ac.kopo.util.DateUtil;
import kr.ac.kopo.util.LoginUtil;
import kr.ac.kopo.util.MessageUtil;
import kr.ac.kopo.util.ValidationUtil;

public class DietWriteController implements Controller {

	@Override
	public String handleRequest(HttpServletRequest request, HttpServletResponse response) throws Exception {
		
		String denied = LoginUtil.checkMember(request);
		if(denied != null) {
			return denied;
		}
		MemberVO loginVO = LoginUtil.getLoginMember(request);
		
		// date=2026-12-06&mealType=아침&foodName=계란&calorie=150&imageName=egg.png
		String date = request.getParameter("date");
		String mealType = request.getParameter("mealType");
		String foodName = request.getParameter("foodName");
		String calorie = request.getParameter("calorie");
		String imageName = request.getParameter("imageName");
		
		// 입력값 검사
		if(!DateUtil.isValidDate(date)) {
			return MessageUtil.back(request, "날짜를 올바르게 입력해 주세요.");
		}
		if(!isMealType(mealType)) {
			return MessageUtil.back(request, "끼니 구분을 선택해 주세요.");
		}
		if(ValidationUtil.isEmpty(foodName)) {
			return MessageUtil.back(request, "음식명을 입력해 주세요.");
		}
		foodName = foodName.trim();
		if(foodName.length() > 50) {
			return MessageUtil.back(request, "음식명은 50자 이하로 입력해 주세요.");
		}
		if(ValidationUtil.isEmpty(calorie) || !calorie.trim().matches("\\d{1,5}")) {
			return MessageUtil.back(request, "칼로리는 0 이상의 정수(kcal)로 입력해 주세요.");
		}
		
		// 식단 사진은 선택 항목 : 입력했다면 형식 확인
		if(ValidationUtil.isEmpty(imageName)) {
			imageName = null;
		} else {
			imageName = imageName.trim();
			if(!ValidationUtil.isImageName(imageName)) {
				return MessageUtil.back(request, "사진 파일명은 jpg, jpeg, png 파일의 이름만 입력할 수 있습니다.");
			}
		}
		
		// DietVO 저장
		DietVO diet = new DietVO();
		diet.setMemberId(loginVO.getId());
		diet.setDietDate(date);
		diet.setMealType(mealType);
		diet.setFoodName(foodName);
		diet.setCalorie(Integer.parseInt(calorie.trim()));
		diet.setImageName(imageName);
		
		// Service 호출
		DietService dietService = new DietServiceImpl();
		dietService.addDiet(diet);
		
		return MessageUtil.go(request, "식단을 등록하였습니다.", "/diary/daily.do?date=" + date);
	}

	private boolean isMealType(String mealType) {
		return "아침".equals(mealType) || "점심".equals(mealType) 
				|| "저녁".equals(mealType) || "간식".equals(mealType);
	}
}
