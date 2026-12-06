package kr.ac.kopo.controller;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import kr.ac.kopo.diary.service.DiaryService;
import kr.ac.kopo.diary.service.DiaryServiceImpl;
import kr.ac.kopo.diary.vo.CalendarVO;
import kr.ac.kopo.member.vo.MemberVO;
import kr.ac.kopo.util.DateUtil;
import kr.ac.kopo.util.LoginUtil;

public class CalendarController implements Controller {

	@Override
	public String handleRequest(HttpServletRequest request, HttpServletResponse response) throws Exception {
		
		// http://localhost:8080/FitDiary-WEB-MVC/diary/calendar.do?ym=2026-12 요청 처리
		
		String denied = LoginUtil.checkMember(request);
		if(denied != null) {
			return denied;
		}
		MemberVO loginVO = LoginUtil.getLoginMember(request);
		
		// 조회할 달 : 없거나 형식이 올바르지 않으면 오늘이 속한 달
		String ym = request.getParameter("ym");
		if(ym == null || !ym.matches("\\d{4}-(0[1-9]|1[0-2])")) {
			ym = DateUtil.today().substring(0, 7);
		}
		
		DiaryService diaryService = new DiaryServiceImpl();
		CalendarVO calendar = diaryService.getCalendar(loginVO.getId(), ym);
		
		request.setAttribute("calendar", calendar);
		
		return "/diary/calendar.jsp";
	}

}
