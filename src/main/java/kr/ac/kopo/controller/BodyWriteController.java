package kr.ac.kopo.controller;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import kr.ac.kopo.body.service.BodyService;
import kr.ac.kopo.body.service.BodyServiceImpl;
import kr.ac.kopo.body.vo.BodyVO;
import kr.ac.kopo.member.vo.MemberVO;
import kr.ac.kopo.util.DateUtil;
import kr.ac.kopo.util.FileUploadUtil;
import kr.ac.kopo.util.LoginUtil;
import kr.ac.kopo.util.MessageUtil;
import kr.ac.kopo.util.ValidationUtil;

public class BodyWriteController implements Controller {

	@Override
	public String handleRequest(HttpServletRequest request, HttpServletResponse response) throws Exception {
		
		String denied = LoginUtil.checkMember(request);
		if(denied != null) {
			return denied;
		}
		MemberVO loginVO = LoginUtil.getLoginMember(request);
		
		// date=2026-12-06&weight=70.5&memo=... + 사진 파일(imageFile)
		String date = request.getParameter("date");
		String weight = request.getParameter("weight");
		String memo = request.getParameter("memo");
		
		// 1. 필수 항목 (날짜)
		if(!DateUtil.isValidDate(date)) {
			return MessageUtil.back(request, "날짜를 올바르게 입력해 주세요.");
		}
		
		// 2. 선택 항목 (체중, 메모) : 체중은 입력한 경우에만 검사, 미입력이면 0 으로 저장
		double weightValue = 0;
		if(!ValidationUtil.isEmpty(weight)) {
			weight = weight.trim();
			if(!weight.matches("\\d{1,3}(\\.\\d)?")) {
				return MessageUtil.back(request, "체중은 소수점 첫째 자리까지 입력해 주세요.");
			}
			weightValue = Double.parseDouble(weight);
			if(weightValue <= 0) {
				return MessageUtil.back(request, "체중은 0보다 큰 값으로 입력해 주세요.");
			}
		}
		if(memo != null && memo.trim().length() > 200) {
			return MessageUtil.back(request, "메모는 200자 이하로 입력해 주세요.");
		}
		if(ValidationUtil.isEmpty(memo)) {
			memo = null;
		} else {
			memo = memo.trim();
		}
		
		// 3. 하루에 한 건만 등록할 수 있다 : 사진을 저장하기 전에 먼저 확인
		BodyService bodyService = new BodyServiceImpl();
		if(bodyService.getBodyByDate(loginVO.getId(), date) != null) {
			return MessageUtil.back(request, "이미 해당 날짜에 등록된 눈바디 기록이 있습니다.");
		}
		
		// 4. 사진은 필수 항목 : images 폴더에 저장
		String imageName = null;
		try {
			imageName = FileUploadUtil.saveImage(request, "imageFile", loginVO.getId());
		} catch(IllegalArgumentException e) {
			return MessageUtil.back(request, e.getMessage());
		}
		if(imageName == null) {
			return MessageUtil.back(request, "눈바디 사진을 선택해 주세요.");
		}
		
		// 5. BodyVO 저장
		BodyVO body = new BodyVO();
		body.setMemberId(loginVO.getId());
		body.setBodyDate(date);
		body.setWeight(weightValue);
		body.setMemo(memo);
		body.setImageName(imageName);
		
		// 6. Service 호출 : Service 와 DB 제약에서 하루 한 건을 한 번 더 확인
		boolean saved = bodyService.addBody(body);
		
		if(!saved) {
			return MessageUtil.back(request, "이미 해당 날짜에 등록된 눈바디 기록이 있습니다.");
		}
		
		return MessageUtil.go(request, "눈바디를 등록하였습니다.", "/body/list.do");
	}

}
