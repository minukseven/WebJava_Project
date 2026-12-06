<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>FitDiary - 회원정보 수정</title>
<link rel="stylesheet" href="${ pageContext.request.contextPath }/css/style.css">
</head>
<body>
	<%@ include file="/common/menu.jsp" %>
	<div class="container">
		<h2>회원정보 수정</h2>
		<form action="${ pageContext.request.contextPath }/member/edit.do" method="post">
			<table class="form-table">
				<tr>
					<th>아이디</th>
					<td><c:out value="${ member.id }" /> <span class="hint">아이디는 변경할 수 없습니다</span></td>
				</tr>
				<tr>
					<th>현재 비밀번호 *</th>
					<td><input type="password" name="currentPassword" maxlength="20"></td>
				</tr>
				<tr>
					<th>이름 *</th>
					<td><input type="text" name="name" maxlength="20" value="<c:out value='${ member.name }' />"></td>
				</tr>
				<tr>
					<th>이메일 *</th>
					<td><input type="text" name="email" maxlength="100" value="<c:out value='${ member.email }' />"></td>
				</tr>
				<tr>
					<th>전화번호</th>
					<td>
						<input type="text" name="phone" maxlength="20" value="<c:out value='${ member.phone }' />">
						<span class="hint">비우고 저장하면 미등록 상태가 됩니다</span>
					</td>
				</tr>
				<tr>
					<th>새 비밀번호</th>
					<td>
						<input type="password" name="newPassword" maxlength="20">
						<span class="hint">바꿀 때만 입력</span>
					</td>
				</tr>
				<tr>
					<th>새 비밀번호 확인</th>
					<td><input type="password" name="newPasswordCheck" maxlength="20"></td>
				</tr>
			</table>
			<div class="btn-area">
				<button type="submit">수정하기</button>
				<a class="btn sub" href="${ pageContext.request.contextPath }/member/detail.do">취소</a>
			</div>
		</form>
	</div>
</body>
</html>
