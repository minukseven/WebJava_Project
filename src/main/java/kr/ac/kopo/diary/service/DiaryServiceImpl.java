package kr.ac.kopo.diary.service;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import kr.ac.kopo.body.service.BodyService;
import kr.ac.kopo.body.service.BodyServiceImpl;
import kr.ac.kopo.diary.dao.DiaryDAO;
import kr.ac.kopo.diary.dao.DiaryDAOImpl;
import kr.ac.kopo.diary.vo.CalendarDayVO;
import kr.ac.kopo.diary.vo.CalendarVO;
import kr.ac.kopo.diary.vo.DailyVO;
import kr.ac.kopo.diet.service.DietService;
import kr.ac.kopo.diet.service.DietServiceImpl;
import kr.ac.kopo.diet.vo.DietVO;
import kr.ac.kopo.diet.vo.MealVO;
import kr.ac.kopo.workout.service.WorkoutService;
import kr.ac.kopo.workout.service.WorkoutServiceImpl;

public class DiaryServiceImpl implements DiaryService {

	private DiaryDAO diaryDao;
	private WorkoutService workoutService;
	private DietService dietService;
	private BodyService bodyService;
	
	public DiaryServiceImpl() {
		diaryDao = new DiaryDAOImpl();
		workoutService = new WorkoutServiceImpl();
		dietService = new DietServiceImpl();
		bodyService = new BodyServiceImpl();
	}

	@Override
	public CalendarVO getCalendar(String memberId, String ym) {
		
		// ym : 2026-12  ->  year = 2026, month = 12
		int year = Integer.parseInt(ym.substring(0, 4));
		int month = Integer.parseInt(ym.substring(5, 7));
		
		LocalDate firstDay = LocalDate.of(year, month, 1);
		LocalDate nextFirstDay = firstDay.plusMonths(1);
		LocalDate today = LocalDate.now();
		
		// 기록이 있는 날짜 (운동, 식단, 눈바디, 총 칼로리)
		List<CalendarDayVO> markList = diaryDao.findMonthMarks(memberId, firstDay.toString(), nextFirstDay.toString());
		
		CalendarVO calendar = new CalendarVO();
		calendar.setYear(year);
		calendar.setMonth(month);
		calendar.setYm(ym);
		calendar.setPrevYm(firstDay.minusMonths(1).toString().substring(0, 7));
		calendar.setNextYm(nextFirstDay.toString().substring(0, 7));
		calendar.setTodayYm(today.toString().substring(0, 7));
		
		// 한 주는 일요일부터 시작한다. (getValue : 월요일=1 ... 일요일=7)
		int blankCount = firstDay.getDayOfWeek().getValue() % 7;
		int lastDay = firstDay.lengthOfMonth();
		
		List<CalendarDayVO> week = new ArrayList<>();
		
		// 1일 앞쪽 빈 칸
		for(int i = 0; i < blankCount; i++) {
			week.add(new CalendarDayVO());
		}
		
		for(int day = 1; day <= lastDay; day++) {
			
			LocalDate date = firstDay.withDayOfMonth(day);
			
			CalendarDayVO cell = new CalendarDayVO();
			cell.setDay(day);
			cell.setDate(date.toString());
			cell.setToday(date.equals(today));
			
			// 이 날짜에 기록이 있으면 표시 정보를 옮겨 담는다
			for(CalendarDayVO mark : markList) {
				if(mark.getDay() == day) {
					cell.setWorkout(mark.isWorkout());
					cell.setDiet(mark.isDiet());
					cell.setBody(mark.isBody());
					cell.setTotalCalorie(mark.getTotalCalorie());
				}
			}
			
			week.add(cell);
			
			// 7칸이 차면 한 주 완성
			if(week.size() == 7) {
				calendar.getWeeks().add(week);
				week = new ArrayList<>();
			}
		}
		
		// 마지막 주 뒤쪽 빈 칸
		if(week.size() > 0) {
			while(week.size() < 7) {
				week.add(new CalendarDayVO());
			}
			calendar.getWeeks().add(week);
		}
		
		return calendar;
	}

	@Override
	public DailyVO getDaily(String memberId, String date) {
		
		DailyVO daily = new DailyVO();
		daily.setDate(date);
		
		// 운동
		daily.setWorkouts(workoutService.getWorkoutListByDate(memberId, date));
		
		// 식단 (끼니별로 묶고 칼로리 합산)
		List<DietVO> dietList = dietService.getDietListByDate(memberId, date);
		List<MealVO> mealList = dietService.makeMealList(dietList);
		daily.setMeals(mealList);
		daily.setDietExists(dietList.size() > 0);
		daily.setTotalCalorie(dietService.getTotalCalorie(mealList));
		
		// 눈바디 (없으면 null)
		daily.setBody(bodyService.getBodyByDate(memberId, date));
		
		return daily;
	}

}
