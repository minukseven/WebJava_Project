<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>FitDiary - 눈바디 비교</title>
<link rel="stylesheet" href="${ pageContext.request.contextPath }/css/style.css">
</head>
<body>
	<%@ include file="/common/menu.jsp" %>
	<div class="container">
		<h2>눈바디 비교</h2>
		
		<c:choose>
			<c:when test="${ notEnough }">
				<p class="none">등록된 눈바디 기록이 2건 미만이라 비교할 수 없습니다.</p>
				<a class="btn" href="${ pageContext.request.contextPath }/body/writeForm.do">눈바디 등록</a>
			</c:when>
			<c:otherwise>
				<form action="${ pageContext.request.contextPath }/body/compare.do" method="get">
					왼쪽
					<select name="no1">
						<option value="">선택</option>
						<c:forEach var="body" items="${ bodyList }">
							<option value="${ body.no }" <c:if test="${ body.no == no1 }">selected</c:if>>${ body.bodyDate }</option>
						</c:forEach>
					</select>
					오른쪽
					<select name="no2">
						<option value="">선택</option>
						<c:forEach var="body" items="${ bodyList }">
							<option value="${ body.no }" <c:if test="${ body.no == no2 }">selected</c:if>>${ body.bodyDate }</option>
						</c:forEach>
					</select>
					<button type="submit">비교하기</button>
				</form>
				
				<c:if test="${ not empty compareMsg }">
					<p class="error"><c:out value="${ compareMsg }" /></p>
				</c:if>
				
				<c:if test="${ not empty first and not empty second }">
					<br>
					<div class="compare">
						<div class="side">
							<h3>${ first.bodyDate }</h3>
							<img class="photo" src="${ pageContext.request.contextPath }/images/<c:out value='${ first.imageName }' />" alt="눈바디 이미지">
							<p>
								<c:choose>
									<c:when test="${ first.weight > 0 }">${ first.weight } kg</c:when>
									<c:otherwise>체중 미입력</c:otherwise>
								</c:choose>
							</p>
						</div>
						<div class="side">
							<h3>${ second.bodyDate }</h3>
							<img class="photo" src="${ pageContext.request.contextPath }/images/<c:out value='${ second.imageName }' />" alt="눈바디 이미지">
							<p>
								<c:choose>
									<c:when test="${ second.weight > 0 }">${ second.weight } kg</c:when>
									<c:otherwise>체중 미입력</c:otherwise>
								</c:choose>
							</p>
						</div>
					</div>
					<c:if test="${ hasDiff }">
						<div class="diff">
							체중 차이 (오른쪽 - 왼쪽) :
							<b>
								<c:choose>
									<c:when test="${ diff > 0 }">+${ diff } kg</c:when>
									<c:otherwise>${ diff } kg</c:otherwise>
								</c:choose>
							</b>
						</div>
					</c:if>
				</c:if>
			</c:otherwise>
		</c:choose>
		
		<div class="btn-area">
			<a class="btn sub" href="${ pageContext.request.contextPath }/body/list.do">목록</a>
		</div>
	</div>
</body>
</html>
