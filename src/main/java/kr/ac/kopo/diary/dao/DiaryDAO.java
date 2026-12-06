package kr.ac.kopo.diary.dao;

import java.util.List;

import kr.ac.kopo.diary.vo.CalendarDayVO;

public interface DiaryDAO {

	/**
	 * 한 달 동안 기록이 있는 날짜 조회
	 * 운동, 식단, 눈바디 중 무엇이 있는지와 그날의 총 섭취 칼로리를 함께 담아서 반환
	 * @param startDate 조회할 달의 1일 (yyyy-MM-dd)
	 * @param nextDate  다음 달의 1일 (yyyy-MM-dd)
	 */
	List<CalendarDayVO> findMonthMarks(String memberId, String startDate, String nextDate);
}
