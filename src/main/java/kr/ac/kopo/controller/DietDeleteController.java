package kr.ac.kopo.controller;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import kr.ac.kopo.diet.service.DietService;
import kr.ac.kopo.diet.service.DietServiceImpl;
import kr.ac.kopo.diet.vo.DietVO;
import kr.ac.kopo.member.vo.MemberVO;
import kr.ac.kopo.util.LoginUtil;
import kr.ac.kopo.util.MessageUtil;
import kr.ac.kopo.util.ValidationUtil;

public class DietDeleteController implements Controller {

	@Override
	public String handleRequest(HttpServletRequest request, HttpServletResponse response) throws Exception {
		
		String denied = LoginUtil.checkMember(request);
		if(denied != null) {
			return denied;
		}
		MemberVO loginVO = LoginUtil.getLoginMember(request);
		
		int no = ValidationUtil.parseInt(request.getParameter("no"), 0);
		
		DietService dietService = new DietServiceImpl();
		
		DietVO saved = dietService.getDiet(no, loginVO.getId());
		if(saved == null) {
			return MessageUtil.go(request, "존재하지 않거나 접근할 수 없는 식단 기록입니다.", "/diary/calendar.do");
		}
		
		dietService.removeDiet(no, loginVO.getId());
		
		// 일별 기록 화면에서 총 섭취 칼로리를 다시 계산해서 보여준다
		return MessageUtil.go(request, "식단을 삭제하였습니다.", "/diary/daily.do?date=" + saved.getDietDate());
	}

}
