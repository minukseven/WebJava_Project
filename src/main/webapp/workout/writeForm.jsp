<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>FitDiary - 운동 기록 등록</title>
<link rel="stylesheet" href="${ pageContext.request.contextPath }/css/style.css">
</head>
<body>
	<%@ include file="/common/menu.jsp" %>
	<div class="container">
		<h2>운동 기록 등록</h2>
		<form action="${ pageContext.request.contextPath }/workout/write.do" method="post">
			<input type="hidden" name="rowCount" value="${ rowCount }">
			<table class="form-table">
				<tr>
					<th>날짜 *</th>
					<td><input type="date" name="date" value="${ date }"></td>
				</tr>
				<tr>
					<th>운동 종목명 *</th>
					<td><input type="text" name="name" maxlength="50"></td>
				</tr>
			</table>
			
			<h3>세트 기록</h3>
			<p class="hint">
				무게(kg)는 0 이상 소수점 첫째 자리까지, 횟수는 1 이상의 정수로 입력합니다. 맨몸 운동은 무게에 0을 입력하세요.
				비워 둔 줄은 저장하지 않으며, 세트는 입력한 순서대로 번호가 붙습니다.
			</p>
			<table>
				<tr>
					<th width="20%">입력 줄</th>
					<th>무게(kg)</th>
					<th>횟수</th>
				</tr>
				<c:forEach var="row" items="${ rows }">
					<tr>
						<td>${ row.setNo }</td>
						<td><input type="number" name="weight${ row.setNo }" min="0" max="999.9" step="0.1"></td>
						<td><input type="number" name="reps${ row.setNo }" min="1" max="9999" step="1"></td>
					</tr>
				</c:forEach>
			</table>
			
			<div class="btn-area">
				<button type="submit">등록하기</button>
				<a class="btn sub" href="${ pageContext.request.contextPath }/diary/daily.do?date=${ date }">취소</a>
			</div>
		</form>
	</div>
</body>
</html>
