package kr.ac.kopo.body.service;

import java.util.List;

import kr.ac.kopo.body.vo.BodyVO;

public interface BodyService {

	/**
	 * 눈바디 등록 (하루 한 건)
	 * @return 등록 성공시 true, 같은 날짜에 이미 기록이 있으면 false
	 */
	boolean addBody(BodyVO body);
	
	/**
	 * @return 본인 기록이 아니거나 없으면 null
	 */
	BodyVO getBody(int no, String memberId);
	
	/**
	 * @return 해당 날짜의 눈바디 기록, 없으면 null
	 */
	BodyVO getBodyByDate(String memberId, String bodyDate);
	
	List<BodyVO> getBodyList(String memberId);
	
	boolean modifyBody(BodyVO body);
	
	boolean removeBody(int no, String memberId);
}
