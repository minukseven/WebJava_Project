package kr.ac.kopo.controller;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import kr.ac.kopo.body.service.BodyService;
import kr.ac.kopo.body.service.BodyServiceImpl;
import kr.ac.kopo.body.vo.BodyVO;
import kr.ac.kopo.member.vo.MemberVO;
import kr.ac.kopo.util.LoginUtil;
import kr.ac.kopo.util.MessageUtil;
import kr.ac.kopo.util.ValidationUtil;

public class BodyDetailController implements Controller {

	@Override
	public String handleRequest(HttpServletRequest request, HttpServletResponse response) throws Exception {
		
		// http://localhost:8080/FitDiary-WEB-MVC/body/detail.do?no=3 요청 처리
		
		String denied = LoginUtil.checkMember(request);
		if(denied != null) {
			return denied;
		}
		MemberVO loginVO = LoginUtil.getLoginMember(request);
		
		int no = ValidationUtil.parseInt(request.getParameter("no"), 0);
		
		BodyService bodyService = new BodyServiceImpl();
		BodyVO body = bodyService.getBody(no, loginVO.getId());
		
		// 없는 기록이거나 다른 회원의 기록
		if(body == null) {
			return MessageUtil.go(request, "존재하지 않거나 접근할 수 없는 눈바디 기록입니다.", "/body/list.do");
		}
		
		request.setAttribute("body", body);
		
		return "/body/detail.jsp";
	}

}
