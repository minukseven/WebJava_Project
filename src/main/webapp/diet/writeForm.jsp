<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>FitDiary - 식단 등록</title>
<link rel="stylesheet" href="${ pageContext.request.contextPath }/css/style.css">
</head>
<body>
	<%@ include file="/common/menu.jsp" %>
	<div class="container">
		<h2>식단 등록</h2>
		<form action="${ pageContext.request.contextPath }/diet/write.do" method="post" enctype="multipart/form-data">
			<table class="form-table">
				<tr>
					<th>날짜 *</th>
					<td><input type="date" name="date" value="${ date }"></td>
				</tr>
				<tr>
					<th>끼니 구분 *</th>
					<td>
						<select name="mealType">
							<option value="아침">아침</option>
							<option value="점심">점심</option>
							<option value="저녁">저녁</option>
							<option value="간식">간식</option>
						</select>
					</td>
				</tr>
				<tr>
					<th>음식명 *</th>
					<td><input type="text" name="foodName" maxlength="50"></td>
				</tr>
				<tr>
					<th>칼로리(kcal) *</th>
					<td><input type="number" name="calorie" min="0" max="99999" step="1"></td>
				</tr>
				<tr>
					<th>식단 사진</th>
					<td>
						<input type="file" name="imageFile" accept=".jpg,.jpeg,.png">
						<span class="hint">선택 입력. jpg, png 파일(5MB 이하)을 고릅니다. 안 고르면 기본 이미지가 표시됩니다.</span>
					</td>
				</tr>
			</table>
			<div class="btn-area">
				<button type="submit">등록하기</button>
				<a class="btn sub" href="${ pageContext.request.contextPath }/diary/daily.do?date=${ date }">취소</a>
			</div>
		</form>
	</div>
</body>
</html>
