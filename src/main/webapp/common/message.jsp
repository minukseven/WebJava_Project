<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%--
	처리 결과 안내 : msg 를 alert 로 보여준 뒤, url 로 이동 (url 이 back 이면 이전 화면으로)
 --%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>FitDiary</title>
<script>
	alert('${ msg }')
	<c:choose>
		<c:when test="${ url == 'back' }">
			history.back()
		</c:when>
		<c:otherwise>
			location.href = '${ pageContext.request.contextPath }${ url }'
		</c:otherwise>
	</c:choose>
</script>
</head>
<body>
</body>
</html>
