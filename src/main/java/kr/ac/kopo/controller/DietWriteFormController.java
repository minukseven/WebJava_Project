package kr.ac.kopo.controller;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import kr.ac.kopo.util.DateUtil;
import kr.ac.kopo.util.LoginUtil;

public class DietWriteFormController implements Controller {

	@Override
	public String handleRequest(HttpServletRequest request, HttpServletResponse response) throws Exception {
		
		String denied = LoginUtil.checkMember(request);
		if(denied != null) {
			return denied;
		}
		
		// 일별 기록 화면에서 선택한 날짜가 기본 입력값
		String date = request.getParameter("date");
		if(!DateUtil.isValidDate(date)) {
			date = DateUtil.today();
		}
		request.setAttribute("date", date);
		
		return "/diet/writeForm.jsp";
	}

}
