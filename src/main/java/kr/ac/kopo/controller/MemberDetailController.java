package kr.ac.kopo.controller;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import kr.ac.kopo.member.service.MemberService;
import kr.ac.kopo.member.service.MemberServiceImpl;
import kr.ac.kopo.member.vo.MemberVO;
import kr.ac.kopo.util.LoginUtil;
import kr.ac.kopo.util.MessageUtil;
import kr.ac.kopo.util.ValidationUtil;

public class MemberDetailController implements Controller {

	@Override
	public String handleRequest(HttpServletRequest request, HttpServletResponse response) throws Exception {
		
		// http://localhost:8080/FitDiary-WEB-MVC/member/detail.do          : 내 정보
		// http://localhost:8080/FitDiary-WEB-MVC/member/detail.do?id=user01 : 관리자가 선택한 회원 정보
		
		String denied = LoginUtil.checkLogin(request);
		if(denied != null) {
			return denied;
		}
		MemberVO loginVO = LoginUtil.getLoginMember(request);
		
		String id = request.getParameter("id");
		
		// id 를 넘기지 않았거나 내 아이디이면 내 정보
		boolean mine = ValidationUtil.isEmpty(id) || id.trim().equals(loginVO.getId());
		
		if(mine) {
			id = loginVO.getId();
		} else {
			// 다른 회원의 정보는 관리자만 조회할 수 있다
			if(!LoginUtil.TYPE_ADMIN.equals(loginVO.getType())) {
				return MessageUtil.go(request, "다른 회원의 정보는 조회할 수 없습니다.", "/diary/calendar.do");
			}
			id = id.trim();
		}
		
		MemberService memberService = new MemberServiceImpl();
		MemberVO member = memberService.getMember(id);
		
		if(member == null) {
			return MessageUtil.go(request, "존재하지 않는 회원입니다.", "/admin/memberList.do");
		}
		if(!mine && !LoginUtil.TYPE_MEMBER.equals(member.getType())) {
			return MessageUtil.go(request, "일반 회원의 정보만 조회할 수 있습니다.", "/admin/memberList.do");
		}
		
		request.setAttribute("member", member);
		request.setAttribute("mine", mine);
		
		return "/member/detail.jsp";
	}

}
