package kr.ac.kopo.controller;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import kr.ac.kopo.member.vo.MemberVO;
import kr.ac.kopo.util.LoginUtil;
import kr.ac.kopo.util.MessageUtil;
import kr.ac.kopo.util.ValidationUtil;
import kr.ac.kopo.workout.service.WorkoutService;
import kr.ac.kopo.workout.service.WorkoutServiceImpl;
import kr.ac.kopo.workout.vo.WorkoutVO;

public class WorkoutDeleteController implements Controller {

	@Override
	public String handleRequest(HttpServletRequest request, HttpServletResponse response) throws Exception {
		
		String denied = LoginUtil.checkMember(request);
		if(denied != null) {
			return denied;
		}
		MemberVO loginVO = LoginUtil.getLoginMember(request);
		
		int no = ValidationUtil.parseInt(request.getParameter("no"), 0);
		
		WorkoutService workoutService = new WorkoutServiceImpl();
		
		WorkoutVO saved = workoutService.getWorkout(no, loginVO.getId());
		if(saved == null) {
			return MessageUtil.go(request, "존재하지 않거나 접근할 수 없는 운동 기록입니다.", "/diary/calendar.do");
		}
		
		// 종목과 세트 기록을 함께 삭제
		workoutService.removeWorkout(no, loginVO.getId());
		
		return MessageUtil.go(request, "운동 기록을 삭제하였습니다.", "/diary/daily.do?date=" + saved.getWorkoutDate());
	}

}
