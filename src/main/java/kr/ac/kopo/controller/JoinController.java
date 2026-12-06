package kr.ac.kopo.controller;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import kr.ac.kopo.member.service.MemberService;
import kr.ac.kopo.member.service.MemberServiceImpl;
import kr.ac.kopo.member.vo.MemberVO;
import kr.ac.kopo.util.MessageUtil;
import kr.ac.kopo.util.ValidationUtil;

public class JoinController implements Controller {

	@Override
	public String handleRequest(HttpServletRequest request, HttpServletResponse response) throws Exception {
		
		String id = request.getParameter("id");
		String password = request.getParameter("password");
		String passwordCheck = request.getParameter("passwordCheck");
		String name = request.getParameter("name");
		String email = request.getParameter("email");
		String phone = request.getParameter("phone");
		
		// 1. 필수 입력 확인 (전화번호는 선택)
		if(ValidationUtil.isEmpty(id) || ValidationUtil.isEmpty(password) || ValidationUtil.isEmpty(passwordCheck)
				|| ValidationUtil.isEmpty(name) || ValidationUtil.isEmpty(email)) {
			return MessageUtil.back(request, "아이디, 비밀번호, 비밀번호 확인, 이름, 이메일은 반드시 입력해 주세요.");
		}
		
		id = id.trim();
		name = name.trim();
		email = email.trim();
		if(ValidationUtil.isEmpty(phone)) {
			phone = null;
		} else {
			phone = phone.trim();
		}
		
		// 2. 비밀번호 확인
		if(!password.equals(passwordCheck)) {
			return MessageUtil.back(request, "비밀번호와 비밀번호 확인이 일치하지 않습니다.");
		}
		
		// 3. 입력 형식, 길이 확인 (DB 컬럼 크기에 맞춘 기준)
		if(!id.matches("[A-Za-z0-9_]{4,20}")) {
			return MessageUtil.back(request, "아이디는 영문, 숫자, _ 로 4자 이상 20자 이하로 입력해 주세요.");
		}
		if(password.length() < 4 || password.length() > 20) {
			return MessageUtil.back(request, "비밀번호는 4자 이상 20자 이하로 입력해 주세요.");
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
		
		// 4. 중복 확인
		MemberService memberService = new MemberServiceImpl();
		if(memberService.isIdUsed(id)) {
			return MessageUtil.back(request, "이미 사용 중인 아이디입니다.");
		}
		if(phone != null && memberService.isPhoneUsed(phone)) {
			return MessageUtil.back(request, "이미 등록된 전화번호입니다.");
		}
		
		// 5. 저장
		MemberVO member = new MemberVO(id, password, name, email, phone);
		memberService.join(member);
		
		return MessageUtil.go(request, "회원가입이 완료되었습니다. 로그인해 주세요.", "/login.do");
	}

}
