<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>FitDiary - 식단 수정</title>
<link rel="stylesheet" href="${ pageContext.request.contextPath }/css/style.css">
</head>
<body>
	<%@ include file="/common/menu.jsp" %>
	<div class="container">
		<h2>식단 수정</h2>
		<form action="${ pageContext.request.contextPath }/diet/edit.do" method="post" enctype="multipart/form-data">
			<input type="hidden" name="no" value="${ diet.no }">
			<table class="form-table">
				<tr>
					<th>날짜</th>
					<td>${ diet.dietDate }</td>
				</tr>
				<tr>
					<th>끼니 구분 *</th>
					<td>
						<select name="mealType">
							<option value="아침" <c:if test="${ diet.mealType == '아침' }">selected</c:if>>아침</option>
							<option value="점심" <c:if test="${ diet.mealType == '점심' }">selected</c:if>>점심</option>
							<option value="저녁" <c:if test="${ diet.mealType == '저녁' }">selected</c:if>>저녁</option>
							<option value="간식" <c:if test="${ diet.mealType == '간식' }">selected</c:if>>간식</option>
						</select>
					</td>
				</tr>
				<tr>
					<th>음식명 *</th>
					<td><input type="text" name="foodName" maxlength="50" value="<c:out value='${ diet.foodName }' />"></td>
				</tr>
				<tr>
					<th>칼로리(kcal) *</th>
					<td><input type="number" name="calorie" min="0" max="99999" step="1" value="${ diet.calorie }"></td>
				</tr>
				<tr>
					<th>식단 사진</th>
					<td>
						<c:if test="${ not empty diet.imageName }">
							<img class="thumb" src="${ pageContext.request.contextPath }/images/<c:out value='${ diet.imageName }' />" alt="현재 사진"><br>
							<label><input type="checkbox" name="deleteImage" value="Y"> 사진 삭제</label><br>
						</c:if>
						<input type="file" name="imageFile" accept=".jpg,.jpeg,.png">
						<span class="hint">새 파일을 고르면 사진이 바뀝니다. 안 고르면 지금 사진이 그대로 유지됩니다.</span>
					</td>
				</tr>
			</table>
			<div class="btn-area">
				<button type="submit">수정하기</button>
				<a class="btn sub" href="${ pageContext.request.contextPath }/diary/daily.do?date=${ diet.dietDate }">취소</a>
			</div>
		</form>
	</div>
</body>
</html>
