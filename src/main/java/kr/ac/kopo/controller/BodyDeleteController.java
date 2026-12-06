package kr.ac.kopo.controller;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import kr.ac.kopo.body.service.BodyService;
import kr.ac.kopo.body.service.BodyServiceImpl;
import kr.ac.kopo.member.vo.MemberVO;
import kr.ac.kopo.util.LoginUtil;
import kr.ac.kopo.util.MessageUtil;
import kr.ac.kopo.util.ValidationUtil;

public class BodyDeleteController implements Controller {

	@Override
	public String handleRequest(HttpServletRequest request, HttpServletResponse response) throws Exception {
		
		String denied = LoginUtil.checkMember(request);
		if(denied != null) {
			return denied;
		}
		MemberVO loginVO = LoginUtil.getLoginMember(request);
		
		int no = ValidationUtil.parseInt(request.getParameter("no"), 0);
		
		BodyService bodyService = new BodyServiceImpl();
		boolean removed = bodyService.removeBody(no, loginVO.getId());
		
		if(!removed) {
			return MessageUtil.go(request, "존재하지 않거나 접근할 수 없는 눈바디 기록입니다.", "/body/list.do");
		}
		
		return MessageUtil.go(request, "눈바디를 삭제하였습니다.", "/body/list.do");
	}

}
