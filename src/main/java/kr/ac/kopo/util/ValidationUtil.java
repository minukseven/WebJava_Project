package kr.ac.kopo.util;

/**
 * 입력값 검사에서 반복해서 쓰는 메소드 모음
 */
public class ValidationUtil {

	/**
	 * @return null 이거나 공백만 있으면 true
	 */
	public static boolean isEmpty(String str) {
		if(str == null) {
			return true;
		}
		if(str.trim().equals("")) {
			return true;
		}
		return false;
	}
	
	/**
	 * 문자열을 정수로 바꾼다. 숫자가 아니면 defaultValue 반환
	 */
	public static int parseInt(String str, int defaultValue) {
		try {
			return Integer.parseInt(str.trim());
		} catch(Exception e) {
			return defaultValue;
		}
	}
	
	/**
	 * 이미지 파일명 검사 : 영문, 숫자, _, - 로 된 이름 + jpg, jpeg, png 확장자만 허용
	 * (images 폴더 안의 파일만 가리키도록 / 같은 경로 문자는 허용하지 않음)
	 */
	public static boolean isImageName(String str) {
		if(str == null) {
			return false;
		}
		return str.matches("(?i)[A-Za-z0-9_\\-]{1,80}\\.(jpg|jpeg|png)");
	}
}
