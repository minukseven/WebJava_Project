<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>FitDiary - 운동 종목별 기록</title>
<link rel="stylesheet" href="${ pageContext.request.contextPath }/css/style.css">
</head>
<body>
	<%@ include file="/common/menu.jsp" %>
	<div class="container">
		<h2>운동 종목별 기록 조회</h2>
		
		<form action="${ pageContext.request.contextPath }/workout/search.do" method="get">
			<input type="text" name="keyword" placeholder="운동 종목명 (예: 벤치)" value="<c:out value='${ keyword }' />">
			<button type="submit">검색</button>
		</form>
		<br>
		
		<c:if test="${ searched }">
			<c:choose>
				<c:when test="${ emptyKeyword }">
					<p class="error">검색할 운동 종목명을 입력해 주세요.</p>
				</c:when>
				<c:when test="${ empty workoutList }">
					<p class="none">검색 결과가 없습니다.</p>
				</c:when>
				<c:otherwise>
					<div class="notice">
						조회된 기록 중 가장 무거운 무게 : <b>${ maxWeight } kg</b>
					</div>
					<br>
					<table>
						<tr>
							<th width="16%">날짜</th>
							<th width="24%">종목</th>
							<th>세트별 기록 (무게 x 횟수)</th>
						</tr>
						<c:forEach var="workout" items="${ workoutList }">
							<tr>
								<td>
									<a href="${ pageContext.request.contextPath }/diary/daily.do?date=${ workout.workoutDate }">${ workout.workoutDate }</a>
								</td>
								<td><c:out value="${ workout.name }" /></td>
								<td>
									<c:forEach var="set" items="${ workout.sets }">
										${ set.setNo }세트 : ${ set.weight }kg x ${ set.reps }회<br>
									</c:forEach>
								</td>
							</tr>
						</c:forEach>
					</table>
				</c:otherwise>
			</c:choose>
		</c:if>
	</div>
</body>
</html>
