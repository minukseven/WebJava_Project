package kr.ac.kopo.controller;

import java.util.List;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import kr.ac.kopo.member.vo.MemberVO;
import kr.ac.kopo.util.LoginUtil;
import kr.ac.kopo.util.MessageUtil;
import kr.ac.kopo.util.ValidationUtil;
import kr.ac.kopo.util.WorkoutSetParser;
import kr.ac.kopo.workout.service.WorkoutService;
import kr.ac.kopo.workout.service.WorkoutServiceImpl;
import kr.ac.kopo.workout.vo.WorkoutSetVO;
import kr.ac.kopo.workout.vo.WorkoutVO;

public class WorkoutEditController implements Controller {

	@Override
	public String handleRequest(HttpServletRequest request, HttpServletResponse response) throws Exception {
		
		String denied = LoginUtil.checkMember(request);
		if(denied != null) {
			return denied;
		}
		MemberVO loginVO = LoginUtil.getLoginMember(request);
		
		int no = ValidationUtil.parseInt(request.getParameter("no"), 0);
		String name = request.getParameter("name");
		
		WorkoutService workoutService = new WorkoutServiceImpl();
		
		// 1. 본인 기록인지 확인 (돌아갈 날짜도 여기서 얻는다)
		WorkoutVO saved = workoutService.getWorkout(no, loginVO.getId());
		if(saved == null) {
			return MessageUtil.go(request, "존재하지 않거나 접근할 수 없는 운동 기록입니다.", "/diary/calendar.do");
		}
		
		// 2. 입력값 검사 (종목명은 비워 둘 수 없고, 세트는 1개 이상 남아 있어야 한다)
		if(ValidationUtil.isEmpty(name)) {
			return MessageUtil.back(request, "운동 종목명을 입력해 주세요.");
		}
		name = name.trim();
		if(name.length() > 50) {
			return MessageUtil.back(request, "운동 종목명은 50자 이하로 입력해 주세요.");
		}
		
		List<WorkoutSetVO> sets = null;
		try {
			sets = WorkoutSetParser.parse(request, WorkoutSetParser.getRowCount(request));
		} catch(IllegalArgumentException e) {
			return MessageUtil.back(request, e.getMessage());
		}
		
		// 3. 수정 (날짜는 바꾸지 않는다)
		WorkoutVO workout = new WorkoutVO();
		workout.setNo(no);
		workout.setMemberId(loginVO.getId());
		workout.setName(name);
		workout.setSets(sets);
		
		workoutService.modifyWorkout(workout);
		
		return MessageUtil.go(request, "운동 기록을 수정하였습니다.", "/diary/daily.do?date=" + saved.getWorkoutDate());
	}

}
