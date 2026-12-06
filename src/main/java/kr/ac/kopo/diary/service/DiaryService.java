package kr.ac.kopo.diary.service;

import kr.ac.kopo.diary.vo.CalendarVO;
import kr.ac.kopo.diary.vo.DailyVO;

public interface DiaryService {

	/**
	 * 월별 캘린더 조회
	 * @param ym 조회할 달 (yyyy-MM)
	 */
	CalendarVO getCalendar(String memberId, String ym);
	
	/**
	 * 일별 기록 조회 (운동, 식단, 눈바디를 한 번에)
	 * @param date 조회할 날짜 (yyyy-MM-dd)
	 */
	DailyVO getDaily(String memberId, String date);
}
