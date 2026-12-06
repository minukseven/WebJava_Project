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

public class DietEditFormController implements Controller {

	@Override
	public String handleRequest(HttpServletRequest request, HttpServletResponse response) throws Exception {
		
		String denied = LoginUtil.checkMember(request);
		if(denied != null) {
			return denied;
		}
		MemberVO loginVO = LoginUtil.getLoginMember(request);
		
		int no = ValidationUtil.parseInt(request.getParameter("no"), 0);
		
		DietService dietService = new DietServiceImpl();
		DietVO diet = dietService.getDiet(no, loginVO.getId());
		
		if(diet == null) {
			return MessageUtil.go(request, "존재하지 않거나 접근할 수 없는 식단 기록입니다.", "/diary/calendar.do");
		}
		
		request.setAttribute("diet", diet);
		
		return "/diet/editForm.jsp";
	}

}
