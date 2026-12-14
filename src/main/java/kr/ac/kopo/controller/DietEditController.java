package kr.ac.kopo.controller;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import kr.ac.kopo.diet.service.DietService;
import kr.ac.kopo.diet.service.DietServiceImpl;
import kr.ac.kopo.diet.vo.DietVO;
import kr.ac.kopo.member.vo.MemberVO;
import kr.ac.kopo.util.FileUploadUtil;
import kr.ac.kopo.util.LoginUtil;
import kr.ac.kopo.util.MessageUtil;
import kr.ac.kopo.util.ValidationUtil;

public class DietEditController implements Controller {

	@Override
	public String handleRequest(HttpServletRequest request, HttpServletResponse response) throws Exception {
		
		String denied = LoginUtil.checkMember(request);
		if(denied != null) {
			return denied;
		}
		MemberVO loginVO = LoginUtil.getLoginMember(request);
		
		int no = ValidationUtil.parseInt(request.getParameter("no"), 0);
		String mealType = request.getParameter("mealType");
		String foodName = request.getParameter("foodName");
		String calorie = request.getParameter("calorie");
		String deleteImage = request.getParameter("deleteImage");
		
		DietService dietService = new DietServiceImpl();
		
		// 1. 본인 기록인지 확인
		DietVO saved = dietService.getDiet(no, loginVO.getId());
		if(saved == null) {
			return MessageUtil.go(request, "존재하지 않거나 접근할 수 없는 식단 기록입니다.", "/diary/calendar.do");
		}
		
		// 2. 입력값 검사
		boolean validMeal = "아침".equals(mealType) || "점심".equals(mealType) 
				|| "저녁".equals(mealType) || "간식".equals(mealType);
		if(!validMeal) {
			return MessageUtil.back(request, "끼니 구분을 선택해 주세요.");
		}
		if(ValidationUtil.isEmpty(foodName)) {
			return MessageUtil.back(request, "음식명은 비워 둘 수 없습니다.");
		}
		foodName = foodName.trim();
		if(foodName.length() > 50) {
			return MessageUtil.back(request, "음식명은 50자 이하로 입력해 주세요.");
		}
		if(ValidationUtil.isEmpty(calorie) || !calorie.trim().matches("\\d{1,5}")) {
			return MessageUtil.back(request, "칼로리는 0 이상의 정수(kcal)로 입력해 주세요.");
		}
		
		// 사진 : 새 파일을 고르면 교체, '사진 삭제'에 체크하면 삭제(기본 이미지 표시), 아무것도 안 하면 그대로
		String imageName = saved.getImageName();
		String newImage = null;
		try {
			newImage = FileUploadUtil.saveImage(request, "imageFile", loginVO.getId());
		} catch(IllegalArgumentException e) {
			return MessageUtil.back(request, e.getMessage());
		}
		if(newImage != null) {
			imageName = newImage;
		} else if("Y".equals(deleteImage)) {
			imageName = null;
		}
		
		// 3. 수정 (날짜는 바꾸지 않는다)
		DietVO diet = new DietVO();
		diet.setNo(no);
		diet.setMemberId(loginVO.getId());
		diet.setMealType(mealType);
		diet.setFoodName(foodName);
		diet.setCalorie(Integer.parseInt(calorie.trim()));
		diet.setImageName(imageName);
		
		dietService.modifyDiet(diet);
		
		return MessageUtil.go(request, "식단을 수정하였습니다.", "/diary/daily.do?date=" + saved.getDietDate());
	}

}
