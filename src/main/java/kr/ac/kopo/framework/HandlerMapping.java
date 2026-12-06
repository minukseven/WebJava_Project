package kr.ac.kopo.framework;

import java.util.HashMap;
import java.util.Map;

import kr.ac.kopo.controller.*;

public class HandlerMapping {

	private Map<String, Controller> mappings;
	
	public HandlerMapping() {
		mappings = new HashMap<String, Controller>();
		
		// 회원 (로그인, 가입, 정보, 탈퇴)
		mappings.put("/login.do", new LoginController());
		mappings.put("/loginProcess.do", new LoginProcessController());
		mappings.put("/logout.do", new LogoutController());
		mappings.put("/joinForm.do", new JoinFormController());
		mappings.put("/join.do", new JoinController());
		mappings.put("/member/detail.do", new MemberDetailController());
		mappings.put("/member/editForm.do", new MemberEditFormController());
		mappings.put("/member/edit.do", new MemberEditController());
		mappings.put("/member/withdrawForm.do", new MemberWithdrawFormController());
		mappings.put("/member/withdraw.do", new MemberWithdrawController());
		
		// 관리자
		mappings.put("/admin/memberList.do", new AdminMemberListController());
		mappings.put("/admin/withdraw.do", new AdminWithdrawController());
		
		// 캘린더, 일별 기록
		mappings.put("/diary/calendar.do", new CalendarController());
		mappings.put("/diary/daily.do", new DailyController());
		
		// 운동 기록
		mappings.put("/workout/writeForm.do", new WorkoutWriteFormController());
		mappings.put("/workout/write.do", new WorkoutWriteController());
		mappings.put("/workout/editForm.do", new WorkoutEditFormController());
		mappings.put("/workout/edit.do", new WorkoutEditController());
		mappings.put("/workout/delete.do", new WorkoutDeleteController());
		mappings.put("/workout/search.do", new WorkoutSearchController());
		
		// 식단 기록
		mappings.put("/diet/writeForm.do", new DietWriteFormController());
		mappings.put("/diet/write.do", new DietWriteController());
		mappings.put("/diet/editForm.do", new DietEditFormController());
		mappings.put("/diet/edit.do", new DietEditController());
		mappings.put("/diet/delete.do", new DietDeleteController());
		
		// 눈바디 기록
		mappings.put("/body/list.do", new BodyListController());
		mappings.put("/body/detail.do", new BodyDetailController());
		mappings.put("/body/writeForm.do", new BodyWriteFormController());
		mappings.put("/body/write.do", new BodyWriteController());
		mappings.put("/body/editForm.do", new BodyEditFormController());
		mappings.put("/body/edit.do", new BodyEditController());
		mappings.put("/body/delete.do", new BodyDeleteController());
		mappings.put("/body/compare.do", new BodyCompareController());
	}
	
	public Controller getController(String uri) {
		return mappings.get(uri);
	}
}
