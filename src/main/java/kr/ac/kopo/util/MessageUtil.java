package kr.ac.kopo.util;

import jakarta.servlet.http.HttpServletRequest;

/**
 * 처리 결과 안내 (/common/message.jsp)
 * 로그인 처리에서 msg, url 을 공유영역에 담아 jsp 로 넘기던 방식을 그대로 가져옴
 */
public class MessageUtil {

	/**
	 * 메세지를 보여준 뒤 url 로 이동
	 * @param url 컨텍스트 경로 뒤의 주소 (예: /diary/calendar.do)
	 * @return 응답할 jsp 파일명
	 */
	public static String go(HttpServletRequest request, String msg, String url) {
		request.setAttribute("msg", msg);
		request.setAttribute("url", url);
		return "/common/message.jsp";
	}
	
	/**
	 * 메세지를 보여준 뒤 이전 화면으로 돌아감 (입력한 내용이 남아 있도록)
	 */
	public static String back(HttpServletRequest request, String msg) {
		return go(request, msg, "back");
	}
}
