package kr.ac.kopo.controller;

import java.util.List;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import kr.ac.kopo.body.service.BodyService;
import kr.ac.kopo.body.service.BodyServiceImpl;
import kr.ac.kopo.body.vo.BodyVO;
import kr.ac.kopo.member.vo.MemberVO;
import kr.ac.kopo.util.LoginUtil;
import kr.ac.kopo.util.ValidationUtil;

/**
 * 눈바디 비교 : 본인의 기록 두 건을 좌우로 나란히 보여준다
 *  - no1, no2 파라미터가 없으면 선택 화면만 보여준다
 */
public class BodyCompareController implements Controller {

	@Override
	public String handleRequest(HttpServletRequest request, HttpServletResponse response) throws Exception {
		
		// http://localhost:8080/FitDiary-WEB-MVC/body/compare.do?no1=3&no2=5 요청 처리
		
		String denied = LoginUtil.checkMember(request);
		if(denied != null) {
			return denied;
		}
		MemberVO loginVO = LoginUtil.getLoginMember(request);
		
		BodyService bodyService = new BodyServiceImpl();
		List<BodyVO> bodyList = bodyService.getBodyList(loginVO.getId());
		request.setAttribute("bodyList", bodyList);
		
		// 기록이 2건 미만이면 비교할 수 없다
		if(bodyList.size() < 2) {
			request.setAttribute("notEnough", true);
			return "/body/compare.jsp";
		}
		
		String no1Str = request.getParameter("no1");
		String no2Str = request.getParameter("no2");
		
		// 처음 들어온 경우 : 선택 화면만 보여준다
		if(no1Str == null && no2Str == null) {
			return "/body/compare.jsp";
		}
		
		int no1 = ValidationUtil.parseInt(no1Str, 0);
		int no2 = ValidationUtil.parseInt(no2Str, 0);
		request.setAttribute("no1", no1);
		request.setAttribute("no2", no2);
		
		// 한 건만 선택했거나 같은 기록을 두 번 선택한 경우
		if(no1 == 0 || no2 == 0) {
			request.setAttribute("compareMsg", "비교할 눈바디 기록을 두 건 선택해 주세요.");
			return "/body/compare.jsp";
		}
		if(no1 == no2) {
			request.setAttribute("compareMsg", "서로 다른 기록을 두 건 선택해 주세요.");
			return "/body/compare.jsp";
		}
		
		// 두 기록 모두 본인의 기록이어야 한다
		BodyVO first = bodyService.getBody(no1, loginVO.getId());
		BodyVO second = bodyService.getBody(no2, loginVO.getId());
		if(first == null || second == null) {
			request.setAttribute("compareMsg", "존재하지 않거나 접근할 수 없는 기록이 선택되었습니다.");
			return "/body/compare.jsp";
		}
		
		request.setAttribute("first", first);
		request.setAttribute("second", second);
		
		// 두 기록에 모두 체중이 있으면 체중 차이(오른쪽 - 왼쪽)를 계산
		if(first.getWeight() > 0 && second.getWeight() > 0) {
			double diff = (second.getWeight() - first.getWeight()) * 10;
			diff = Math.round(diff) / 10.0;
			
			request.setAttribute("hasDiff", true);
			request.setAttribute("diff", diff);
		}
		
		return "/body/compare.jsp";
	}

}
