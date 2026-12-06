package kr.ac.kopo.util;

import java.time.LocalDate;

/**
 * 날짜 처리 (yyyy-MM-dd 문자열 기준)
 * 이 프로젝트에서 날짜 계산이 필요한 곳은 캘린더뿐이라 여기에 모아 둠
 */
public class DateUtil {

	/**
	 * @return yyyy-MM-dd 형식이고 실제로 있는 날짜이면 true
	 */
	public static boolean isValidDate(String date) {
		if(date == null) {
			return false;
		}
		try {
			LocalDate.parse(date);
			return true;
		} catch(Exception e) {
			return false;
		}
	}
	
	/**
	 * @return 오늘 날짜 (yyyy-MM-dd)
	 */
	public static String today() {
		return LocalDate.now().toString();
	}
}
