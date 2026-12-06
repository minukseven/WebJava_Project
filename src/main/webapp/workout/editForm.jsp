<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>FitDiary - 운동 기록 수정</title>
<link rel="stylesheet" href="${ pageContext.request.contextPath }/css/style.css">
</head>
<body>
	<%@ include file="/common/menu.jsp" %>
	<div class="container">
		<h2>운동 기록 수정</h2>
		<form action="${ pageContext.request.contextPath }/workout/edit.do" method="post">
			<input type="hidden" name="no" value="${ workout.no }">
			<input type="hidden" name="rowCount" value="${ rowCount }">
			<table class="form-table">
				<tr>
					<th>날짜</th>
					<td>${ workout.workoutDate }</td>
				</tr>
				<tr>
					<th>운동 종목명 *</th>
					<td><input type="text" name="name" maxlength="50" value="<c:out value='${ workout.name }' />"></td>
				</tr>
			</table>
			
			<h3>세트 기록</h3>
			<p class="hint">
				세트를 지우려면 그 줄의 무게와 횟수를 모두 비우세요. 아래 빈 줄에 입력하면 세트가 추가됩니다.
				세트는 1개 이상 남아 있어야 하고, 저장하면 번호가 위에서부터 다시 매겨집니다.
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
						<td>
							<input type="number" name="weight${ row.setNo }" min="0" max="999.9" step="0.1"
								value="<c:if test="${ row.reps > 0 }">${ row.weight }</c:if>">
						</td>
						<td>
							<input type="number" name="reps${ row.setNo }" min="1" max="9999" step="1"
								value="<c:if test="${ row.reps > 0 }">${ row.reps }</c:if>">
						</td>
					</tr>
				</c:forEach>
			</table>
			
			<div class="btn-area">
				<button type="submit">수정하기</button>
				<a class="btn sub" href="${ pageContext.request.contextPath }/diary/daily.do?date=${ workout.workoutDate }">취소</a>
			</div>
		</form>
	</div>
</body>
</html>
