<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>FitDiary - 회원 탈퇴</title>
<link rel="stylesheet" href="${ pageContext.request.contextPath }/css/style.css">
</head>
<body>
	<%@ include file="/common/menu.jsp" %>
	<div class="container">
		<h2>회원 탈퇴</h2>
		<div class="notice">
			탈퇴하면 회원정보와 운동, 식단, 눈바디 기록이 모두 삭제되고 되돌릴 수 없습니다.
		</div>
		<form action="${ pageContext.request.contextPath }/member/withdraw.do" method="post"
			onsubmit="return confirm('정말 탈퇴하시겠습니까?')">
			<table class="form-table">
				<tr>
					<th>현재 비밀번호</th>
					<td><input type="password" name="currentPassword" maxlength="20"></td>
				</tr>
			</table>
			<div class="btn-area">
				<button type="submit" class="danger">탈퇴하기</button>
				<a class="btn sub" href="${ pageContext.request.contextPath }/member/detail.do">취소</a>
			</div>
		</form>
	</div>
</body>
</html>
