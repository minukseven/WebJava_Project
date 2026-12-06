<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>FitDiary</title>
<link rel="stylesheet" href="${ pageContext.request.contextPath }/css/style.css">
</head>
<body>
	<%@ include file="/common/menu.jsp" %>
	<div class="container">
		<h2>FitDiary - 운동 및 식단 기록 다이어리</h2>
		<p>날짜별로 운동 세트, 식단과 칼로리, 눈바디 사진을 기록하고 캘린더로 한눈에 확인하세요.</p>
		
		<c:choose>
			<c:when test="${ empty userVO }">
				<div class="btn-area">
					<a class="btn" href="${ pageContext.request.contextPath }/login.do">로그인</a>
					<a class="btn sub" href="${ pageContext.request.contextPath }/joinForm.do">회원가입</a>
				</div>
			</c:when>
			<c:when test="${ userVO.type == 'A' }">
				<p><c:out value="${ userVO.name }" />님, 관리자로 로그인했습니다.</p>
				<div class="btn-area">
					<a class="btn" href="${ pageContext.request.contextPath }/admin/memberList.do">회원 목록</a>
				</div>
			</c:when>
			<c:otherwise>
				<p>[<c:out value="${ userVO.name }" />(<c:out value="${ userVO.id }" />)]님 환영합니다</p>
				<div class="btn-area">
					<a class="btn" href="${ pageContext.request.contextPath }/diary/calendar.do">이번 달 캘린더</a>
				</div>
			</c:otherwise>
		</c:choose>
	</div>
</body>
</html>
