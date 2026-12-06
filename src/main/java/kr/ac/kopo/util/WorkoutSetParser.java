package kr.ac.kopo.util;

import java.util.ArrayList;
import java.util.List;

import jakarta.servlet.http.HttpServletRequest;
import kr.ac.kopo.workout.vo.WorkoutSetVO;

/**
 * 운동 등록/수정 화면에서 넘어온 세트 입력값 처리
 * 입력 칸 이름 : weight1, reps1, weight2, reps2 ... (칸 수는 rowCount 로 전달)
 */
public class WorkoutSetParser {

	/**
	 * 화면에서 넘어온 입력 칸 수 (잘못된 값이면 5)
	 */
	public static int getRowCount(HttpServletRequest request) {
		int rowCount = ValidationUtil.parseInt(request.getParameter("rowCount"), 5);
		if(rowCount < 1 || rowCount > 30) {
			rowCount = 5;
		}
		return rowCount;
	}
	
	/**
	 * 세트 입력값을 검사해서 WorkoutSetVO 목록으로 만든다
	 * - 무게와 횟수가 모두 빈 줄은 건너뛴다 (세트 삭제와 같은 효과)
	 * - 세트 번호는 입력 순서대로 1부터 다시 매긴다
	 * @throws IllegalArgumentException 입력 오류 (예외 메세지를 사용자에게 안내)
	 */
	public static List<WorkoutSetVO> parse(HttpServletRequest request, int rowCount) {
		
		List<WorkoutSetVO> sets = new ArrayList<>();
		int setNo = 1;
		
		for(int i = 1; i <= rowCount; i++) {
			String weightStr = request.getParameter("weight" + i);
			String repsStr = request.getParameter("reps" + i);
			
			boolean weightEmpty = ValidationUtil.isEmpty(weightStr);
			boolean repsEmpty = ValidationUtil.isEmpty(repsStr);
			
			// 빈 줄
			if(weightEmpty && repsEmpty) {
				continue;
			}
			if(weightEmpty || repsEmpty) {
				throw new IllegalArgumentException(i + "번째 줄은 무게와 횟수를 모두 입력해 주세요. (맨몸 운동은 무게에 0)");
			}
			
			weightStr = weightStr.trim();
			repsStr = repsStr.trim();
			
			if(!weightStr.matches("\\d{1,3}(\\.\\d)?")) {
				throw new IllegalArgumentException(i + "번째 줄의 무게는 0 이상, 소수점 첫째 자리까지 입력해 주세요.");
			}
			if(!repsStr.matches("[1-9]\\d{0,3}")) {
				throw new IllegalArgumentException(i + "번째 줄의 횟수는 1 이상의 정수로 입력해 주세요.");
			}
			
			WorkoutSetVO set = new WorkoutSetVO();
			set.setSetNo(setNo);
			set.setWeight(Double.parseDouble(weightStr));
			set.setReps(Integer.parseInt(repsStr));
			
			sets.add(set);
			setNo++;
		}
		
		if(sets.size() == 0) {
			throw new IllegalArgumentException("세트를 1개 이상 입력해 주세요.");
		}
		
		return sets;
	}
}
