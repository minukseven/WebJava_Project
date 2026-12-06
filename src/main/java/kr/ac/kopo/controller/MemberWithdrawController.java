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

/**
 * 회원 본인 탈퇴 (회원정보와 운동, 식단, 눈바디 기록을 함께 삭제)
 */
public class MemberWithdrawController implements Controller {

	@Override
	public String handleRequest(HttpServletRequest request, HttpServletResponse response) throws Exception {
		
		String denied = LoginUtil.checkMember(request);
		if(denied != null) {
			return denied;
		}
		MemberVO loginVO = LoginUtil.getLoginMember(request);
		
		String currentPassword = request.getParameter("currentPassword");
		if(ValidationUtil.isEmpty(currentPassword)) {
			return MessageUtil.back(request, "현재 비밀번호를 입력해 주세요.");
		}
		
		MemberService memberService = new MemberServiceImpl();
		
		MemberVO checkVO = new MemberVO(loginVO.getId(), currentPassword);
		if(memberService.login(checkVO) == null) {
			return MessageUtil.back(request, "현재 비밀번호가 일치하지 않습니다.");
		}
		
		memberService.withdraw(loginVO.getId());
		
		// 탈퇴한 계정의 로그인 상태 해제
		HttpSession session = request.getSession();
		session.invalidate();
		
		return MessageUtil.go(request, "탈퇴가 완료되었습니다.", "/login.do");
	}

}
