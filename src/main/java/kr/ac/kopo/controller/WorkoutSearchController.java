package kr.ac.kopo.controller;

import java.util.List;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import kr.ac.kopo.member.vo.MemberVO;
import kr.ac.kopo.util.LoginUtil;
import kr.ac.kopo.util.ValidationUtil;
import kr.ac.kopo.workout.service.WorkoutService;
import kr.ac.kopo.workout.service.WorkoutServiceImpl;
import kr.ac.kopo.workout.vo.WorkoutVO;

/**
 * 운동 종목별 기록 조회
 *  - keyword 파라미터가 없으면 검색 화면만 보여준다
 *  - keyword 가 비어 있으면 입력 안내, 있으면 검색 결과 출력
 */
public class WorkoutSearchController implements Controller {

	@Override
	public String handleRequest(HttpServletRequest request, HttpServletResponse response) throws Exception {
		
		String denied = LoginUtil.checkMember(request);
		if(denied != null) {
			return denied;
		}
		MemberVO loginVO = LoginUtil.getLoginMember(request);
		
		String keyword = request.getParameter("keyword");
		
		// 처음 들어온 경우
		if(keyword == null) {
			return "/workout/search.jsp";
		}
		
		request.setAttribute("keyword", keyword.trim());
		request.setAttribute("searched", true);
		
		if(ValidationUtil.isEmpty(keyword)) {
			request.setAttribute("emptyKeyword", true);
			return "/workout/search.jsp";
		}
		
		WorkoutService workoutService = new WorkoutServiceImpl();
		List<WorkoutVO> workoutList = workoutService.searchWorkout(loginVO.getId(), keyword.trim());
		
		request.setAttribute("workoutList", workoutList);
		request.setAttribute("maxWeight", workoutService.getMaxWeight(workoutList));
		
		return "/workout/search.jsp";
	}

}
