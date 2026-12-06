package kr.ac.kopo.workout.service;

import java.util.List;

import kr.ac.kopo.workout.dao.WorkoutDAO;
import kr.ac.kopo.workout.dao.WorkoutDAOImpl;
import kr.ac.kopo.workout.vo.WorkoutSetVO;
import kr.ac.kopo.workout.vo.WorkoutVO;

public class WorkoutServiceImpl implements WorkoutService {

	private WorkoutDAO workoutDao;
	
	public WorkoutServiceImpl() {
		workoutDao = new WorkoutDAOImpl();
	}

	@Override
	public void addWorkout(WorkoutVO workout) {
		workoutDao.save(workout);
	}

	@Override
	public WorkoutVO getWorkout(int no, String memberId) {
		return workoutDao.findByNoAndMember(no, memberId);
	}

	@Override
	public List<WorkoutVO> getWorkoutListByDate(String memberId, String workoutDate) {
		return workoutDao.findByDate(memberId, workoutDate);
	}

	@Override
	public List<WorkoutVO> searchWorkout(String memberId, String keyword) {
		return workoutDao.findByKeyword(memberId, keyword);
	}

	@Override
	public boolean modifyWorkout(WorkoutVO workout) {
		int count = workoutDao.update(workout);
		return count > 0;
	}

	@Override
	public boolean removeWorkout(int no, String memberId) {
		int count = workoutDao.delete(no, memberId);
		return count > 0;
	}

	@Override
	public double getMaxWeight(List<WorkoutVO> workoutList) {
		
		double maxWeight = 0;
		for(WorkoutVO workout : workoutList) {
			for(WorkoutSetVO set : workout.getSets()) {
				if(set.getWeight() > maxWeight) {
					maxWeight = set.getWeight();
				}
			}
		}
		return maxWeight;
	}

}
