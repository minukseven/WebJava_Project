package kr.ac.kopo.controller;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import kr.ac.kopo.member.service.MemberService;
import kr.ac.kopo.member.service.MemberServiceImpl;
import kr.ac.kopo.member.vo.MemberVO;
import kr.ac.kopo.util.LoginUtil;
import kr.ac.kopo.util.MessageUtil;
import kr.ac.kopo.util.ValidationUtil;

public class LoginProcessController implements Controller {

	@Override
	public String handleRequest(HttpServletRequest request, HttpServletResponse response) throws Exception {
		
		/*
		 * 작업순서
		 * 1. 사용자가 입력한 id, password 추출
		 * 2. DB(t_member)에서 입력한 id와 password에 해당하는 사용자가 존재여부 파악
		 * 3-1. 해당 사용자가 없다면 로그인폼 페이지로 응답
		 * 3-2. 해당 사용자가 있다면 세션에 사용자 등록 후, 회원은 캘린더, 관리자는 회원목록으로 응답
		 */
		
		String id = request.getParameter("id");
		String password = request.getParameter("password");
		
		if(ValidationUtil.isEmpty(id) || ValidationUtil.isEmpty(password)) {
			return MessageUtil.back(request, "아이디와 비밀번호를 입력해 주세요.");
		}
		
		MemberVO loginVO = new MemberVO(id.trim(), password);
		
		MemberService memberService = new MemberServiceImpl();
		MemberVO userVO = memberService.login(loginVO);
		
		if(userVO == null) {
			// 로그인 실패
			return MessageUtil.go(request, "아이디 또는 비밀번호가 일치하지 않습니다.", "/login.do");
		}
		
		// 로그인 성공 : 세션 등록
		HttpSession session = request.getSession();
		session.setAttribute("userVO", userVO);
		
		String url = "/diary/calendar.do";
		if(LoginUtil.TYPE_ADMIN.equals(userVO.getType())) {
			url = "/admin/memberList.do";
		}
		
		return MessageUtil.go(request, "로그인되었습니다.", url);
	}

}
