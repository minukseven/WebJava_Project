package kr.ac.kopo.util;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;
import kr.ac.kopo.member.vo.MemberVO;

/**
 * 로그인 여부, 권한 확인
 * 세션에는 로그인할 때 "userVO" 이름으로 MemberVO 를 저장해 둔다
 */
public class LoginUtil {

	public static final String TYPE_MEMBER = "U";
	public static final String TYPE_ADMIN  = "A";
	
	/**
	 * @return 로그인한 회원정보, 로그인 상태가 아니면 null
	 */
	public static MemberVO getLoginMember(HttpServletRequest request) {
		HttpSession session = request.getSession();
		MemberVO loginVO = (MemberVO) session.getAttribute("userVO");
		return loginVO;
	}
	
	/**
	 * 일반 회원 전용 기능 접근 확인
	 * @return 접근 가능하면 null, 불가능하면 안내 메세지 페이지 주소
	 */
	public static String checkMember(HttpServletRequest request) {
		MemberVO loginVO = getLoginMember(request);
		if(loginVO == null) {
			return MessageUtil.go(request, "로그인이 필요한 기능입니다.", "/login.do");
		}
		if(!TYPE_MEMBER.equals(loginVO.getType())) {
			return MessageUtil.go(request, "일반 회원만 사용할 수 있는 기능입니다.", "/admin/memberList.do");
		}
		return null;
	}
	
	/**
	 * 관리자 전용 기능 접근 확인
	 * @return 접근 가능하면 null, 불가능하면 안내 메세지 페이지 주소
	 */
	public static String checkAdmin(HttpServletRequest request) {
		MemberVO loginVO = getLoginMember(request);
		if(loginVO == null) {
			return MessageUtil.go(request, "로그인이 필요한 기능입니다.", "/login.do");
		}
		if(!TYPE_ADMIN.equals(loginVO.getType())) {
			return MessageUtil.go(request, "관리자만 사용할 수 있는 기능입니다.", "/");
		}
		return null;
	}
	
	/**
	 * 로그인 여부만 확인 (회원, 관리자 모두 가능한 기능)
	 */
	public static String checkLogin(HttpServletRequest request) {
		MemberVO loginVO = getLoginMember(request);
		if(loginVO == null) {
			return MessageUtil.go(request, "로그인이 필요한 기능입니다.", "/login.do");
		}
		return null;
	}
}
