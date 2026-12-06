package kr.ac.kopo.controller;

import java.util.ArrayList;
import java.util.List;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import kr.ac.kopo.member.vo.MemberVO;
import kr.ac.kopo.util.LoginUtil;
import kr.ac.kopo.util.MessageUtil;
import kr.ac.kopo.util.ValidationUtil;
import kr.ac.kopo.workout.service.WorkoutService;
import kr.ac.kopo.workout.service.WorkoutServiceImpl;
import kr.ac.kopo.workout.vo.WorkoutSetVO;
import kr.ac.kopo.workout.vo.WorkoutVO;

public class WorkoutEditFormController implements Controller {

	@Override
	public String handleRequest(HttpServletRequest request, HttpServletResponse response) throws Exception {
		
		// http://localhost:8080/FitDiary-WEB-MVC/workout/editForm.do?no=3 요청 처리
		
		String denied = LoginUtil.checkMember(request);
		if(denied != null) {
			return denied;
		}
		MemberVO loginVO = LoginUtil.getLoginMember(request);
		
		int no = ValidationUtil.parseInt(request.getParameter("no"), 0);
		
		WorkoutService workoutService = new WorkoutServiceImpl();
		WorkoutVO workout = workoutService.getWorkout(no, loginVO.getId());
		
		// 없는 기록이거나 다른 회원의 기록
		if(workout == null) {
			return MessageUtil.go(request, "존재하지 않거나 접근할 수 없는 운동 기록입니다.", "/diary/calendar.do");
		}
		
		// 기존 세트 + 추가로 입력할 수 있는 빈 줄 3개
		List<WorkoutSetVO> rows = new ArrayList<>(workout.getSets());
		int setNo = rows.size() + 1;
		for(int i = 0; i < 3; i++) {
			WorkoutSetVO row = new WorkoutSetVO();
			row.setSetNo(setNo);
			rows.add(row);
			setNo++;
		}
		
		request.setAttribute("workout", workout);
		request.setAttribute("rows", rows);
		request.setAttribute("rowCount", rows.size());
		
		return "/workout/editForm.jsp";
	}

}
