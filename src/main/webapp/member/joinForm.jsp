<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>FitDiary - 회원가입</title>
<link rel="stylesheet" href="${ pageContext.request.contextPath }/css/style.css">
</head>
<body>
	<%@ include file="/common/menu.jsp" %>
	<div class="container">
		<h2>회원가입</h2>
		<form action="${ pageContext.request.contextPath }/join.do" method="post">
			<table class="form-table">
				<tr>
					<th>아이디 *</th>
					<td>
						<input type="text" name="id" maxlength="20">
						<span class="hint">영문, 숫자, _ 4~20자</span>
					</td>
				</tr>
				<tr>
					<th>비밀번호 *</th>
					<td>
						<input type="password" name="password" maxlength="20">
						<span class="hint">4~20자</span>
					</td>
				</tr>
				<tr>
					<th>비밀번호 확인 *</th>
					<td><input type="password" name="passwordCheck" maxlength="20"></td>
				</tr>
				<tr>
					<th>이름 *</th>
					<td><input type="text" name="name" maxlength="20"></td>
				</tr>
				<tr>
					<th>이메일 *</th>
					<td><input type="text" name="email" maxlength="100"></td>
				</tr>
				<tr>
					<th>전화번호</th>
					<td>
						<input type="text" name="phone" maxlength="20">
						<span class="hint">선택 입력 (숫자와 -)</span>
					</td>
				</tr>
			</table>
			<div class="btn-area">
				<button type="submit">가입하기</button>
				<a class="btn sub" href="${ pageContext.request.contextPath }/login.do">취소</a>
			</div>
		</form>
	</div>
</body>
</html>
