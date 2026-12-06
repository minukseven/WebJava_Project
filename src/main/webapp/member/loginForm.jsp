<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>FitDiary - 로그인</title>
<link rel="stylesheet" href="${ pageContext.request.contextPath }/css/style.css">
</head>
<body>
	<%@ include file="/common/menu.jsp" %>
	<div class="container">
		<h2>로그인</h2>
		<form action="${ pageContext.request.contextPath }/loginProcess.do" method="post">
			<table class="form-table">
				<tr>
					<th>ID</th>
					<td><input type="text" name="id"></td>
				</tr>
				<tr>
					<th>PASSWORD</th>
					<td><input type="password" name="password"></td>
				</tr>
			</table>
			<div class="btn-area">
				<button type="submit">로그인</button>
				<a class="btn sub" href="${ pageContext.request.contextPath }/joinForm.do">회원가입</a>
			</div>
		</form>
	</div>
</body>
</html>
