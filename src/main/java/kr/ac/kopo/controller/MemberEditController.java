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

public class MemberEditController implements Controller {

	@Override
	public String handleRequest(HttpServletRequest request, HttpServletResponse response) throws Exception {
		
		String denied = LoginUtil.checkMember(request);
		if(denied != null) {
			return denied;
		}
		MemberVO loginVO = LoginUtil.getLoginMember(request);
		
		String currentPassword = request.getParameter("currentPassword");
		String name = request.getParameter("name");
		String email = request.getParameter("email");
		String phone = request.getParameter("phone");
		String newPassword = request.getParameter("newPassword");
		String newPasswordCheck = request.getParameter("newPasswordCheck");
		
		MemberService memberService = new MemberServiceImpl();
		
		// 1. 현재 비밀번호 확인
		if(ValidationUtil.isEmpty(currentPassword)) {
			return MessageUtil.back(request, "현재 비밀번호를 입력해 주세요.");
		}
		MemberVO checkVO = new MemberVO(loginVO.getId(), currentPassword);
		if(memberService.login(checkVO) == null) {
			return MessageUtil.back(request, "현재 비밀번호가 일치하지 않습니다.");
		}
		
		// 2. 필수 입력, 형식 확인
		if(ValidationUtil.isEmpty(name) || ValidationUtil.isEmpty(email)) {
			return MessageUtil.back(request, "이름과 이메일은 비워 둘 수 없습니다.");
		}
		name = name.trim();
		email = email.trim();
		if(ValidationUtil.isEmpty(phone)) {
			phone = null;
		} else {
			phone = phone.trim();
		}
		
		if(name.length() > 20) {
			return MessageUtil.back(request, "이름은 20자 이하로 입력해 주세요.");
		}
		if(email.length() > 100 || !email.contains("@")) {
			return MessageUtil.back(request, "이메일 형식이 올바르지 않습니다.");
		}
		if(phone != null && !phone.matches("[0-9\\-]{9,20}")) {
			return MessageUtil.back(request, "전화번호는 숫자와 - 만 사용해서 입력해 주세요.");
		}
		
		// 3. 전화번호는 입력한 경우에만 다른 회원과 중복 확인
		if(phone != null && memberService.isPhoneUsedByOther(phone, loginVO.getId())) {
			return MessageUtil.back(request, "이미 다른 회원이 사용 중인 전화번호입니다.");
		}
		
		// 4. 새 비밀번호는 입력한 경우에만 변경 (미입력이면 기존 비밀번호 유지)
		String savePassword = null;
		if(!ValidationUtil.isEmpty(newPassword)) {
			if(!newPassword.equals(newPasswordCheck)) {
				return MessageUtil.back(request, "새 비밀번호와 확인 값이 일치하지 않습니다.");
			}
			if(newPassword.length() < 4 || newPassword.length() > 20) {
				return MessageUtil.back(request, "비밀번호는 4자 이상 20자 이하로 입력해 주세요.");
			}
			savePassword = newPassword;
		}
		
		// 5. 저장
		MemberVO member = new MemberVO(loginVO.getId(), savePassword, name, email, phone);
		memberService.modifyMember(member);
		
		// 세션의 회원정보도 최신으로 바꿔 둔다
		HttpSession session = request.getSession();
		session.setAttribute("userVO", memberService.getMember(loginVO.getId()));
		
		return MessageUtil.go(request, "회원정보를 수정하였습니다.", "/member/detail.do");
	}

}
