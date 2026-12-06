<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%-- 모든 화면 위쪽에 붙는 메뉴 : 로그인한 사용자(userVO)에 따라 다르게 보인다 --%>
<div class="menu">
	<a class="logo" href="${ pageContext.request.contextPath }/">FitDiary</a>
	<c:choose>
		<c:when test="${ empty userVO }">
			<a href="${ pageContext.request.contextPath }/login.do">로그인</a>
			<a href="${ pageContext.request.contextPath }/joinForm.do">회원가입</a>
		</c:when>
		<c:when test="${ userVO.type == 'A' }">
			<a href="${ pageContext.request.contextPath }/admin/memberList.do">회원 목록</a>
			<a href="${ pageContext.request.contextPath }/member/detail.do">내 정보</a>
			<a href="${ pageContext.request.contextPath }/logout.do">로그아웃</a>
			<span class="who">관리자 <c:out value="${ userVO.name }" /></span>
		</c:when>
		<c:otherwise>
			<a href="${ pageContext.request.contextPath }/diary/calendar.do">캘린더</a>
			<a href="${ pageContext.request.contextPath }/workout/search.do">운동 검색</a>
			<a href="${ pageContext.request.contextPath }/body/list.do">눈바디</a>
			<a href="${ pageContext.request.contextPath }/member/detail.do">내 정보</a>
			<a href="${ pageContext.request.contextPath }/logout.do">로그아웃</a>
			<span class="who"><c:out value="${ userVO.name }" />(<c:out value="${ userVO.id }" />)님</span>
		</c:otherwise>
	</c:choose>
</div>
