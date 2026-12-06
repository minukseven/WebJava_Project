<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>FitDiary - 눈바디 등록</title>
<link rel="stylesheet" href="${ pageContext.request.contextPath }/css/style.css">
</head>
<body>
	<%@ include file="/common/menu.jsp" %>
	<div class="container">
		<h2>눈바디 등록</h2>
		<form action="${ pageContext.request.contextPath }/body/write.do" method="post">
			<table class="form-table">
				<tr>
					<th>날짜 *</th>
					<td>
						<input type="date" name="date" value="${ date }">
						<span class="hint">하루에 한 건만 등록할 수 있습니다</span>
					</td>
				</tr>
				<tr>
					<th>이미지 *</th>
					<td>
						<input type="text" name="imageName" maxlength="90" placeholder="예: body_sample1.png">
						<span class="hint">images 폴더에 있는 jpg, png 파일명을 적습니다.</span>
					</td>
				</tr>
				<tr>
					<th>체중(kg)</th>
					<td><input type="number" name="weight" min="0.1" max="999.9" step="0.1"></td>
				</tr>
				<tr>
					<th>메모</th>
					<td><textarea rows="4" name="memo"></textarea></td>
				</tr>
			</table>
			<div class="btn-area">
				<button type="submit">등록하기</button>
				<a class="btn sub" href="${ pageContext.request.contextPath }/body/list.do">취소</a>
			</div>
		</form>
	</div>
</body>
</html>
