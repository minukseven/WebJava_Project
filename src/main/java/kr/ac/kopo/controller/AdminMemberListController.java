package kr.ac.kopo.controller;

import java.util.List;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import kr.ac.kopo.member.service.MemberService;
import kr.ac.kopo.member.service.MemberServiceImpl;
import kr.ac.kopo.member.vo.MemberVO;
import kr.ac.kopo.util.LoginUtil;
import kr.ac.kopo.util.ValidationUtil;

/**
 * 관리자 : 일반 회원 목록 조회 + 검색 (검색어가 없으면 전체 목록)
 */
public class AdminMemberListController implements Controller {

	@Override
	public String handleRequest(HttpServletRequest request, HttpServletResponse response) throws Exception {
		
		String denied = LoginUtil.checkAdmin(request);
		if(denied != null) {
			return denied;
		}
		
		String searchType = request.getParameter("searchType");
		String keyword = request.getParameter("keyword");
		
		// 검색 기준은 id 또는 name 만 사용
		if(!"name".equals(searchType)) {
			searchType = "id";
		}
		if(keyword == null) {
			keyword = "";
		}
		keyword = keyword.trim();
		
		MemberService memberService = new MemberServiceImpl();
		List<MemberVO> memberList = memberService.getMemberList(searchType, keyword);
		
		request.setAttribute("memberList", memberList);
		request.setAttribute("searchType", searchType);
		request.setAttribute("keyword", keyword);
		request.setAttribute("searched", !ValidationUtil.isEmpty(keyword));
		
		return "/admin/memberList.jsp";
	}

}
