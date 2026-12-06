package kr.ac.kopo.controller;

import java.util.List;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import kr.ac.kopo.body.service.BodyService;
import kr.ac.kopo.body.service.BodyServiceImpl;
import kr.ac.kopo.body.vo.BodyVO;
import kr.ac.kopo.member.vo.MemberVO;
import kr.ac.kopo.util.LoginUtil;

public class BodyListController implements Controller {

	@Override
	public String handleRequest(HttpServletRequest request, HttpServletResponse response) throws Exception {
		
		String denied = LoginUtil.checkMember(request);
		if(denied != null) {
			return denied;
		}
		MemberVO loginVO = LoginUtil.getLoginMember(request);
		
		BodyService bodyService = new BodyServiceImpl();
		List<BodyVO> bodyList = bodyService.getBodyList(loginVO.getId());
		
		// 공유영역 등록
		request.setAttribute("bodyList", bodyList);
		
		return "/body/list.jsp";
	}

}
