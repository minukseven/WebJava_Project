<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>FitDiary - 일별 기록</title>
<link rel="stylesheet" href="${ pageContext.request.contextPath }/css/style.css">
</head>
<body>
	<%@ include file="/common/menu.jsp" %>
	<div class="container">
		<h2>${ daily.date } 기록</h2>
		<a class="btn sub" href="${ pageContext.request.contextPath }/diary/calendar.do?ym=${ ym }">캘린더로</a>
		
		<%-- ===================== 운동 ===================== --%>
		<h3>운동</h3>
		<c:choose>
			<c:when test="${ empty daily.workouts }">
				<p class="none">등록된 운동 기록이 없습니다.</p>
			</c:when>
			<c:otherwise>
				<c:forEach var="workout" items="${ daily.workouts }">
					<div class="card">
						<div class="card-head">
							<b><c:out value="${ workout.name }" /></b>
							<span class="actions">
								<a class="btn sub" href="${ pageContext.request.contextPath }/workout/editForm.do?no=${ workout.no }">수정</a>
								<form class="inline" action="${ pageContext.request.contextPath }/workout/delete.do" method="post"
									onsubmit="return confirm('운동 기록을 삭제하시겠습니까? 세트 기록도 함께 삭제됩니다.')">
									<input type="hidden" name="no" value="${ workout.no }">
									<button type="submit" class="danger">삭제</button>
								</form>
							</span>
						</div>
						<table>
							<tr>
								<th width="20%">세트</th>
								<th>무게(kg)</th>
								<th>횟수</th>
							</tr>
							<c:forEach var="set" items="${ workout.sets }">
								<tr>
									<td>${ set.setNo }</td>
									<td>${ set.weight }</td>
									<td>${ set.reps }</td>
								</tr>
							</c:forEach>
						</table>
					</div>
				</c:forEach>
			</c:otherwise>
		</c:choose>
		<a class="btn" href="${ pageContext.request.contextPath }/workout/writeForm.do?date=${ daily.date }">운동 기록 추가</a>
		
		<%-- ===================== 식단 ===================== --%>
		<h3>식단</h3>
		<c:choose>
			<c:when test="${ not daily.dietExists }">
				<p class="none">등록된 식단 기록이 없습니다.</p>
			</c:when>
			<c:otherwise>
				<c:forEach var="meal" items="${ daily.meals }">
					<div class="card">
						<div class="meal-title">
							<b>${ meal.mealType }</b>
							<c:if test="${ not empty meal.foods }">
								<span class="sum">${ meal.totalCalorie } kcal</span>
							</c:if>
						</div>
						<c:choose>
							<c:when test="${ empty meal.foods }">
								<p class="none">기록 없음</p>
							</c:when>
							<c:otherwise>
								<c:forEach var="food" items="${ meal.foods }">
									<div class="food">
										<%-- 사진이 없으면 기본 이미지 --%>
										<c:choose>
											<c:when test="${ empty food.imageName }">
												<img class="thumb" src="${ pageContext.request.contextPath }/images/default-diet.png" alt="기본 이미지">
											</c:when>
											<c:otherwise>
												<img class="thumb" src="${ pageContext.request.contextPath }/images/<c:out value='${ food.imageName }' />" alt="식단 사진">
											</c:otherwise>
										</c:choose>
										<div class="info">
											<c:out value="${ food.foodName }" /> / ${ food.calorie } kcal
										</div>
										<div>
											<a class="btn sub" href="${ pageContext.request.contextPath }/diet/editForm.do?no=${ food.no }">수정</a>
											<form class="inline" action="${ pageContext.request.contextPath }/diet/delete.do" method="post"
												onsubmit="return confirm('식단 기록을 삭제하시겠습니까? 등록한 사진 정보도 함께 삭제됩니다.')">
												<input type="hidden" name="no" value="${ food.no }">
												<button type="submit" class="danger">삭제</button>
											</form>
										</div>
									</div>
								</c:forEach>
							</c:otherwise>
						</c:choose>
					</div>
				</c:forEach>
				<div class="total">총 섭취 칼로리 : ${ daily.totalCalorie } kcal</div>
			</c:otherwise>
		</c:choose>
		<a class="btn" href="${ pageContext.request.contextPath }/diet/writeForm.do?date=${ daily.date }">식단 추가</a>
		
		<%-- ===================== 눈바디 ===================== --%>
		<h3>눈바디</h3>
		<c:choose>
			<c:when test="${ empty daily.body }">
				<p class="none">등록된 눈바디 기록이 없습니다.</p>
				<a class="btn" href="${ pageContext.request.contextPath }/body/writeForm.do?date=${ daily.date }">눈바디 등록</a>
			</c:when>
			<c:otherwise>
				<div class="card">
					<div class="food">
						<img class="thumb" src="${ pageContext.request.contextPath }/images/<c:out value='${ daily.body.imageName }' />" alt="눈바디 이미지">
						<div class="info">
							체중 :
							<c:choose>
								<c:when test="${ daily.body.weight > 0 }">${ daily.body.weight } kg</c:when>
								<c:otherwise>미입력</c:otherwise>
							</c:choose>
							<br>
							메모 : <c:out value="${ daily.body.memo }" />
						</div>
						<div>
							<a class="btn sub" href="${ pageContext.request.contextPath }/body/detail.do?no=${ daily.body.no }">상세 보기</a>
						</div>
					</div>
				</div>
			</c:otherwise>
		</c:choose>
	</div>
</body>
</html>
