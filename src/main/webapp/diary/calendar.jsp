<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>FitDiary - 캘린더</title>
<link rel="stylesheet" href="${ pageContext.request.contextPath }/css/style.css">
</head>
<body>
	<%@ include file="/common/menu.jsp" %>
	<div class="container">
		<h2>월별 캘린더</h2>
		
		<div class="cal-head">
			<a class="btn sub" href="${ pageContext.request.contextPath }/diary/calendar.do?ym=${ calendar.prevYm }">이전 달</a>
			<span class="title">${ calendar.year }년 ${ calendar.month }월</span>
			<a class="btn sub" href="${ pageContext.request.contextPath }/diary/calendar.do?ym=${ calendar.nextYm }">다음 달</a>
			<a class="btn" href="${ pageContext.request.contextPath }/diary/calendar.do?ym=${ calendar.todayYm }">오늘</a>
		</div>
		
		<table class="calendar">
			<tr>
				<th>일</th>
				<th>월</th>
				<th>화</th>
				<th>수</th>
				<th>목</th>
				<th>금</th>
				<th>토</th>
			</tr>
			<c:forEach var="week" items="${ calendar.weeks }">
				<tr>
					<c:forEach var="day" items="${ week }">
						<c:choose>
							<%-- 1일 앞, 마지막 날 뒤의 빈 칸 --%>
							<c:when test="${ day.day == 0 }">
								<td class="empty"></td>
							</c:when>
							<c:otherwise>
								<td <c:if test="${ day.today }">class="today"</c:if>>
									<a href="${ pageContext.request.contextPath }/diary/daily.do?date=${ day.date }">
										<span class="num">${ day.day }</span>
										<c:if test="${ day.workout }"><span class="tag workout">운동</span></c:if>
										<c:if test="${ day.diet }">
											<span class="tag diet">식단</span>
											<span class="kcal">${ day.totalCalorie } kcal</span>
										</c:if>
										<c:if test="${ day.body }"><span class="tag body">눈바디</span></c:if>
									</a>
								</td>
							</c:otherwise>
						</c:choose>
					</c:forEach>
				</tr>
			</c:forEach>
		</table>
		<p class="hint">날짜를 누르면 그날의 기록을 볼 수 있습니다. 초록 동그라미가 오늘입니다.</p>
	</div>
</body>
</html>
