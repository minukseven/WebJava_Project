package kr.ac.kopo.controller;

import java.util.ArrayList;
import java.util.List;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import kr.ac.kopo.util.DateUtil;
import kr.ac.kopo.util.LoginUtil;
import kr.ac.kopo.workout.vo.WorkoutSetVO;

public class WorkoutWriteFormController implements Controller {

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
		
		// 세트 입력 칸 5줄 (무게, 횟수를 비워 둔 줄은 저장하지 않는다)
		List<WorkoutSetVO> rows = new ArrayList<>();
		for(int i = 1; i <= 5; i++) {
			WorkoutSetVO row = new WorkoutSetVO();
			row.setSetNo(i);
			rows.add(row);
		}
		
		request.setAttribute("date", date);
		request.setAttribute("rows", rows);
		request.setAttribute("rowCount", rows.size());
		
		return "/workout/writeForm.jsp";
	}

}
