<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>FitDiary - 회원 정보</title>
<link rel="stylesheet" href="${ pageContext.request.contextPath }/css/style.css">
</head>
<body>
	<%@ include file="/common/menu.jsp" %>
	<div class="container">
		<h2>
			<c:choose>
				<c:when test="${ mine }">내 정보</c:when>
				<c:otherwise>회원 상세정보</c:otherwise>
			</c:choose>
		</h2>
		<%-- 비밀번호는 표시하지 않는다 --%>
		<table class="form-table">
			<tr>
				<th>아이디</th>
				<td><c:out value="${ member.id }" /></td>
			</tr>
			<tr>
				<th>이름</th>
				<td><c:out value="${ member.name }" /></td>
			</tr>
			<tr>
				<th>전화번호</th>
				<td>
					<c:choose>
						<c:when test="${ empty member.phone }">미등록</c:when>
						<c:otherwise><c:out value="${ member.phone }" /></c:otherwise>
					</c:choose>
				</td>
			</tr>
			<tr>
				<th>이메일</th>
				<td><c:out value="${ member.email }" /></td>
			</tr>
			<tr>
				<th>가입일</th>
				<td>${ member.regDate }</td>
			</tr>
		</table>
		
		<div class="btn-area">
			<c:choose>
				<c:when test="${ mine and member.type == 'U' }">
					<a class="btn" href="${ pageContext.request.contextPath }/member/editForm.do">정보 수정</a>
					<a class="btn danger" href="${ pageContext.request.contextPath }/member/withdrawForm.do">회원 탈퇴</a>
				</c:when>
				<c:when test="${ not mine }">
					<a class="btn sub" href="${ pageContext.request.contextPath }/admin/memberList.do">목록</a>
					<form class="inline" action="${ pageContext.request.contextPath }/admin/withdraw.do" method="post"
						onsubmit="return confirm('해당 회원을 탈퇴 처리하시겠습니까? 회원정보와 모든 기록이 삭제됩니다.')">
						<input type="hidden" name="id" value="<c:out value='${ member.id }' />">
						<button type="submit" class="danger">탈퇴 처리</button>
					</form>
				</c:when>
			</c:choose>
		</div>
	</div>
</body>
</html>
