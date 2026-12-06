package kr.ac.kopo.controller;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import kr.ac.kopo.diary.service.DiaryService;
import kr.ac.kopo.diary.service.DiaryServiceImpl;
import kr.ac.kopo.diary.vo.DailyVO;
import kr.ac.kopo.member.vo.MemberVO;
import kr.ac.kopo.util.DateUtil;
import kr.ac.kopo.util.LoginUtil;
import kr.ac.kopo.util.MessageUtil;
import kr.ac.kopo.util.ValidationUtil;

public class DailyController implements Controller {

	@Override
	public String handleRequest(HttpServletRequest request, HttpServletResponse response) throws Exception {
		
		// http://localhost:8080/FitDiary-WEB-MVC/diary/daily.do?date=2026-12-06 요청 처리
		
		String denied = LoginUtil.checkMember(request);
		if(denied != null) {
			return denied;
		}
		MemberVO loginVO = LoginUtil.getLoginMember(request);
		
		String date = request.getParameter("date");
		if(ValidationUtil.isEmpty(date)) {
			date = DateUtil.today();
		}
		if(!DateUtil.isValidDate(date)) {
			return MessageUtil.go(request, "올바르지 않은 날짜입니다.", "/diary/calendar.do");
		}
		
		DiaryService diaryService = new DiaryServiceImpl();
		DailyVO daily = diaryService.getDaily(loginVO.getId(), date);
		
		request.setAttribute("daily", daily);
		request.setAttribute("ym", date.substring(0, 7));
		
		return "/diary/daily.jsp";
	}

}
