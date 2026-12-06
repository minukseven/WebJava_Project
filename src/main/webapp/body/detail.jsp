<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>FitDiary - 눈바디 상세</title>
<link rel="stylesheet" href="${ pageContext.request.contextPath }/css/style.css">
</head>
<body>
	<%@ include file="/common/menu.jsp" %>
	<div class="container">
		<h2>눈바디 상세</h2>
		<table class="form-table">
			<tr>
				<th>날짜</th>
				<td>${ body.bodyDate }</td>
			</tr>
			<tr>
				<th>이미지</th>
				<td>
					<img class="photo" src="${ pageContext.request.contextPath }/images/<c:out value='${ body.imageName }' />" alt="눈바디 이미지">
				</td>
			</tr>
			<tr>
				<th>체중</th>
				<td>
					<c:choose>
						<c:when test="${ body.weight > 0 }">${ body.weight } kg</c:when>
						<c:otherwise>미입력</c:otherwise>
					</c:choose>
				</td>
			</tr>
			<tr>
				<th>메모</th>
				<td><c:out value="${ body.memo }" /></td>
			</tr>
		</table>
		
		<div class="btn-area">
			<a class="btn sub" href="${ pageContext.request.contextPath }/body/list.do">목록</a>
			<a class="btn" href="${ pageContext.request.contextPath }/body/editForm.do?no=${ body.no }">수정</a>
			<form class="inline" action="${ pageContext.request.contextPath }/body/delete.do" method="post"
				onsubmit="return confirm('눈바디 기록을 삭제하시겠습니까? 등록한 이미지 정보도 함께 삭제됩니다.')">
				<input type="hidden" name="no" value="${ body.no }">
				<button type="submit" class="danger">삭제</button>
			</form>
		</div>
	</div>
</body>
</html>
