package kr.ac.kopo.controller;

import java.util.List;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import kr.ac.kopo.member.vo.MemberVO;
import kr.ac.kopo.util.DateUtil;
import kr.ac.kopo.util.LoginUtil;
import kr.ac.kopo.util.MessageUtil;
import kr.ac.kopo.util.ValidationUtil;
import kr.ac.kopo.util.WorkoutSetParser;
import kr.ac.kopo.workout.service.WorkoutService;
import kr.ac.kopo.workout.service.WorkoutServiceImpl;
import kr.ac.kopo.workout.vo.WorkoutSetVO;
import kr.ac.kopo.workout.vo.WorkoutVO;

public class WorkoutWriteController implements Controller {

	@Override
	public String handleRequest(HttpServletRequest request, HttpServletResponse response) throws Exception {
		
		String denied = LoginUtil.checkMember(request);
		if(denied != null) {
			return denied;
		}
		MemberVO loginVO = LoginUtil.getLoginMember(request);
		
		// date=2026-12-06&name=벤치프레스&weight1=60&reps1=10 ... 
		String date = request.getParameter("date");
		String name = request.getParameter("name");
		
		if(!DateUtil.isValidDate(date)) {
			return MessageUtil.back(request, "날짜를 올바르게 입력해 주세요.");
		}
		if(ValidationUtil.isEmpty(name)) {
			return MessageUtil.back(request, "운동 종목명을 입력해 주세요.");
		}
		name = name.trim();
		if(name.length() > 50) {
			return MessageUtil.back(request, "운동 종목명은 50자 이하로 입력해 주세요.");
		}
		
		// 세트 입력값 검사
		List<WorkoutSetVO> sets = null;
		try {
			sets = WorkoutSetParser.parse(request, WorkoutSetParser.getRowCount(request));
		} catch(IllegalArgumentException e) {
			return MessageUtil.back(request, e.getMessage());
		}
		
		// WorkoutVO 저장
		WorkoutVO workout = new WorkoutVO();
		workout.setMemberId(loginVO.getId());
		workout.setWorkoutDate(date);
		workout.setName(name);
		workout.setSets(sets);
		
		// Service 호출
		WorkoutService workoutService = new WorkoutServiceImpl();
		workoutService.addWorkout(workout);
		
		return MessageUtil.go(request, "운동 기록을 등록하였습니다.", "/diary/daily.do?date=" + date);
	}

}
