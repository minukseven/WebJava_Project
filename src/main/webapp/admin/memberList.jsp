<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>FitDiary - 회원 목록</title>
<link rel="stylesheet" href="${ pageContext.request.contextPath }/css/style.css">
</head>
<body>
	<%@ include file="/common/menu.jsp" %>
	<div class="container">
		<h2>회원 목록</h2>
		
		<form action="${ pageContext.request.contextPath }/admin/memberList.do" method="get">
			<select name="searchType">
				<option value="id" <c:if test="${ searchType == 'id' }">selected</c:if>>아이디</option>
				<option value="name" <c:if test="${ searchType == 'name' }">selected</c:if>>이름</option>
			</select>
			<input type="text" name="keyword" value="<c:out value='${ keyword }' />">
			<button type="submit">검색</button>
			<a class="btn sub" href="${ pageContext.request.contextPath }/admin/memberList.do">전체 보기</a>
		</form>
		<br>
		
		<c:choose>
			<c:when test="${ empty memberList }">
				<c:choose>
					<c:when test="${ searched }">
						<p class="none">검색 결과가 없습니다.</p>
					</c:when>
					<c:otherwise>
						<p class="none">가입한 일반 회원이 없습니다.</p>
					</c:otherwise>
				</c:choose>
			</c:when>
			<c:otherwise>
				<table>
					<tr>
						<th>아이디</th>
						<th>이름</th>
						<th>전화번호</th>
						<th>이메일</th>
					</tr>
					<c:forEach var="member" items="${ memberList }">
						<tr>
							<td>
								<a href="${ pageContext.request.contextPath }/member/detail.do?id=<c:out value='${ member.id }' />">
									<c:out value="${ member.id }" />
								</a>
							</td>
							<td><c:out value="${ member.name }" /></td>
							<td>
								<c:choose>
									<c:when test="${ empty member.phone }">미등록</c:when>
									<c:otherwise><c:out value="${ member.phone }" /></c:otherwise>
								</c:choose>
							</td>
							<td><c:out value="${ member.email }" /></td>
						</tr>
					</c:forEach>
				</table>
			</c:otherwise>
		</c:choose>
	</div>
</body>
</html>
