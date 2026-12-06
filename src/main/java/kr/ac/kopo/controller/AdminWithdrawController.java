package kr.ac.kopo.controller;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import kr.ac.kopo.member.service.MemberService;
import kr.ac.kopo.member.service.MemberServiceImpl;
import kr.ac.kopo.member.vo.MemberVO;
import kr.ac.kopo.util.LoginUtil;
import kr.ac.kopo.util.MessageUtil;
import kr.ac.kopo.util.ValidationUtil;

/**
 * 관리자 : 일반 회원 탈퇴 처리
 */
public class AdminWithdrawController implements Controller {

	@Override
	public String handleRequest(HttpServletRequest request, HttpServletResponse response) throws Exception {
		
		String denied = LoginUtil.checkAdmin(request);
		if(denied != null) {
			return denied;
		}
		
		String id = request.getParameter("id");
		if(ValidationUtil.isEmpty(id)) {
			return MessageUtil.go(request, "탈퇴 처리할 회원을 선택해 주세요.", "/admin/memberList.do");
		}
		
		MemberService memberService = new MemberServiceImpl();
		MemberVO member = memberService.getMember(id.trim());
		
		if(member == null) {
			return MessageUtil.go(request, "존재하지 않는 회원입니다.", "/admin/memberList.do");
		}
		// 관리자 계정은 탈퇴 처리할 수 없다
		if(!LoginUtil.TYPE_MEMBER.equals(member.getType())) {
			return MessageUtil.go(request, "관리자 계정은 탈퇴 처리할 수 없습니다.", "/admin/memberList.do");
		}
		
		memberService.withdraw(member.getId());
		
		return MessageUtil.go(request, "회원을 탈퇴 처리하였습니다.", "/admin/memberList.do");
	}

}
