<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>FitDiary - 눈바디 목록</title>
<link rel="stylesheet" href="${ pageContext.request.contextPath }/css/style.css">
</head>
<body>
	<%@ include file="/common/menu.jsp" %>
	<div class="container">
		<h2>눈바디 목록</h2>
		
		<c:choose>
			<c:when test="${ empty bodyList }">
				<p class="none">등록된 눈바디 기록이 없습니다.</p>
			</c:when>
			<c:otherwise>
				<table>
					<tr>
						<th width="20%">날짜</th>
						<th width="20%">이미지</th>
						<th>체중</th>
						<th width="15%">상세</th>
					</tr>
					<c:forEach var="body" items="${ bodyList }">
						<tr>
							<td>${ body.bodyDate }</td>
							<td>
								<img class="thumb" src="${ pageContext.request.contextPath }/images/<c:out value='${ body.imageName }' />" alt="눈바디 이미지">
							</td>
							<td>
								<c:choose>
									<c:when test="${ body.weight > 0 }">${ body.weight } kg</c:when>
									<c:otherwise>-</c:otherwise>
								</c:choose>
							</td>
							<td>
								<a href="${ pageContext.request.contextPath }/body/detail.do?no=${ body.no }">보기</a>
							</td>
						</tr>
					</c:forEach>
				</table>
			</c:otherwise>
		</c:choose>
		
		<div class="btn-area">
			<a class="btn" href="${ pageContext.request.contextPath }/body/writeForm.do">눈바디 등록</a>
			<a class="btn sub" href="${ pageContext.request.contextPath }/body/compare.do">눈바디 비교</a>
		</div>
	</div>
</body>
</html>
