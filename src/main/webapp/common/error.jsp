<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>FitDiary - 오류</title>
<link rel="stylesheet" href="${ pageContext.request.contextPath }/css/style.css">
</head>
<body>
	<%@ include file="/common/menu.jsp" %>
	<div class="container">
		<h2>처리 중 오류가 발생했습니다</h2>
		<p>요청을 처리하지 못했습니다. 주소를 확인하거나 잠시 뒤에 다시 시도해 주세요.</p>
		<p class="hint">계속 같은 오류가 나면 DB 연결(ConnectionFactory)과 Tomcat 콘솔의 오류 내용을 확인해 보세요.</p>
		<div class="btn-area">
			<a class="btn" href="${ pageContext.request.contextPath }/">처음으로</a>
		</div>
	</div>
</body>
</html>
