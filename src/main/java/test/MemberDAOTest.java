package test;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;

import org.junit.jupiter.api.Test;

import kr.ac.kopo.member.dao.MemberDAO;
import kr.ac.kopo.member.dao.MemberDAOImpl;
import kr.ac.kopo.member.vo.MemberVO;

/**
 * DB 연결 확인용 테스트 (02_샘플데이터.sql 실행 후)
 * 파일에서 우클릭 > Run As > JUnit Test
 */
public class MemberDAOTest {

	@Test
	public void 로그인성공테스트() throws Exception {
		MemberVO loginVO = new MemberVO("user01", "user1234");
		MemberDAO dao = new MemberDAOImpl();
		assertNotNull(dao.findByIdandPassword(loginVO));
	}

	@Test
	public void 로그인실패테스트() throws Exception {
		MemberVO loginVO = new MemberVO("user01", "틀린비밀번호");
		MemberDAO dao = new MemberDAOImpl();
		assertNull(dao.findByIdandPassword(loginVO));
	}
}
