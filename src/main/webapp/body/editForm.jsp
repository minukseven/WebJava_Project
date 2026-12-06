<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>FitDiary - 눈바디 수정</title>
<link rel="stylesheet" href="${ pageContext.request.contextPath }/css/style.css">
</head>
<body>
	<%@ include file="/common/menu.jsp" %>
	<div class="container">
		<h2>눈바디 수정</h2>
		<form action="${ pageContext.request.contextPath }/body/edit.do" method="post">
			<input type="hidden" name="no" value="${ body.no }">
			<table class="form-table">
				<tr>
					<th>날짜</th>
					<td>${ body.bodyDate } <span class="hint">등록한 날짜는 바꿀 수 없습니다</span></td>
				</tr>
				<tr>
					<th>이미지 *</th>
					<td>
						<input type="text" name="imageName" maxlength="90" value="<c:out value='${ body.imageName }' />">
						<span class="hint">이미지는 필수 항목이라 비울 수 없습니다. 다른 파일명으로 바꾸면 교체됩니다.</span>
					</td>
				</tr>
				<tr>
					<th>체중(kg)</th>
					<td>
						<input type="number" name="weight" min="0.1" max="999.9" step="0.1"
							value="<c:if test="${ body.weight > 0 }">${ body.weight }</c:if>">
						<span class="hint">비우면 미입력으로 저장됩니다</span>
					</td>
				</tr>
				<tr>
					<th>메모</th>
					<td><textarea rows="4" name="memo"><c:out value="${ body.memo }" /></textarea></td>
				</tr>
			</table>
			<div class="btn-area">
				<button type="submit">수정하기</button>
				<a class="btn sub" href="${ pageContext.request.contextPath }/body/detail.do?no=${ body.no }">취소</a>
			</div>
		</form>
	</div>
</body>
</html>
