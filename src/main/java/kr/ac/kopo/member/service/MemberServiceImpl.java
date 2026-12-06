package kr.ac.kopo.member.service;

import java.util.List;

import kr.ac.kopo.member.dao.MemberDAO;
import kr.ac.kopo.member.dao.MemberDAOImpl;
import kr.ac.kopo.member.vo.MemberVO;

public class MemberServiceImpl implements MemberService {

	private MemberDAO memberDao;
	
	public MemberServiceImpl() {
		memberDao = new MemberDAOImpl();
	}

	@Override
	public MemberVO login(MemberVO loginVO) {
		return memberDao.findByIdandPassword(loginVO);
	}

	@Override
	public boolean isIdUsed(String id) {
		return memberDao.countById(id) > 0;
	}

	@Override
	public boolean isPhoneUsed(String phone) {
		return memberDao.countByPhone(phone) > 0;
	}

	@Override
	public boolean isPhoneUsedByOther(String phone, String id) {
		return memberDao.countByPhoneExceptId(phone, id) > 0;
	}

	@Override
	public void join(MemberVO member) {
		memberDao.save(member);
	}

	@Override
	public MemberVO getMember(String id) {
		return memberDao.findById(id);
	}

	@Override
	public void modifyMember(MemberVO member) {
		memberDao.update(member);
	}

	@Override
	public void withdraw(String id) {
		memberDao.delete(id);
	}

	@Override
	public List<MemberVO> getMemberList(String searchType, String keyword) {
		return memberDao.findList(searchType, keyword);
	}

}
