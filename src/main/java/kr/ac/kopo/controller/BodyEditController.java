package kr.ac.kopo.controller;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import kr.ac.kopo.body.service.BodyService;
import kr.ac.kopo.body.service.BodyServiceImpl;
import kr.ac.kopo.body.vo.BodyVO;
import kr.ac.kopo.member.vo.MemberVO;
import kr.ac.kopo.util.FileUploadUtil;
import kr.ac.kopo.util.LoginUtil;
import kr.ac.kopo.util.MessageUtil;
import kr.ac.kopo.util.ValidationUtil;

public class BodyEditController implements Controller {

	@Override
	public String handleRequest(HttpServletRequest request, HttpServletResponse response) throws Exception {
		
		String denied = LoginUtil.checkMember(request);
		if(denied != null) {
			return denied;
		}
		MemberVO loginVO = LoginUtil.getLoginMember(request);
		
		int no = ValidationUtil.parseInt(request.getParameter("no"), 0);
		String weight = request.getParameter("weight");
		String memo = request.getParameter("memo");
		
		BodyService bodyService = new BodyServiceImpl();
		
		// 1. 본인 기록인지 확인
		BodyVO saved = bodyService.getBody(no, loginVO.getId());
		if(saved == null) {
			return MessageUtil.go(request, "존재하지 않거나 접근할 수 없는 눈바디 기록입니다.", "/body/list.do");
		}
		
		// 2. 사진 : 새 파일을 고르면 교체, 안 고르면 기존 사진 유지 (눈바디 사진은 필수라 삭제는 없음)
		String imageName = saved.getImageName();
		String newImage = null;
		try {
			newImage = FileUploadUtil.saveImage(request, "imageFile", loginVO.getId());
		} catch(IllegalArgumentException e) {
			return MessageUtil.back(request, e.getMessage());
		}
		if(newImage != null) {
			imageName = newImage;
		}
		
		// 3. 체중을 비우면 미입력(0)으로 저장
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
		
		// 4. 수정
		BodyVO body = new BodyVO();
		body.setNo(no);
		body.setMemberId(loginVO.getId());
		body.setWeight(weightValue);
		body.setMemo(memo);
		body.setImageName(imageName);
		
		bodyService.modifyBody(body);
		
		return MessageUtil.go(request, "눈바디를 수정하였습니다.", "/body/detail.do?no=" + no);
	}

}
