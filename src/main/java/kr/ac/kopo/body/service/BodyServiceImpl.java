package kr.ac.kopo.body.service;

import java.util.List;

import kr.ac.kopo.body.dao.BodyDAO;
import kr.ac.kopo.body.dao.BodyDAOImpl;
import kr.ac.kopo.body.vo.BodyVO;

public class BodyServiceImpl implements BodyService {

	private BodyDAO bodyDao;
	
	public BodyServiceImpl() {
		bodyDao = new BodyDAOImpl();
	}

	@Override
	public boolean addBody(BodyVO body) {
		
		// 같은 날짜에 이미 등록된 눈바디가 있으면 저장하지 않는다
		BodyVO saved = bodyDao.findByDate(body.getMemberId(), body.getBodyDate());
		if(saved != null) {
			return false;
		}
		
		bodyDao.save(body);
		return true;
	}

	@Override
	public BodyVO getBody(int no, String memberId) {
		return bodyDao.findByNoAndMember(no, memberId);
	}

	@Override
	public BodyVO getBodyByDate(String memberId, String bodyDate) {
		return bodyDao.findByDate(memberId, bodyDate);
	}

	@Override
	public List<BodyVO> getBodyList(String memberId) {
		return bodyDao.findAll(memberId);
	}

	@Override
	public boolean modifyBody(BodyVO body) {
		int count = bodyDao.update(body);
		return count > 0;
	}

	@Override
	public boolean removeBody(int no, String memberId) {
		int count = bodyDao.delete(no, memberId);
		return count > 0;
	}

}
