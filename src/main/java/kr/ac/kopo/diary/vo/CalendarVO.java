package kr.ac.kopo.diary.vo;

import java.util.ArrayList;
import java.util.List;

public class CalendarVO {

	private int year;
	private int month;
	private String ym;	// 현재 달 (yyyy-MM)
	private String prevYm;	// 이전 달
	private String nextYm;	// 다음 달
	private String todayYm;	// 오늘이 속한 달
	private List<List<CalendarDayVO>> weeks = new ArrayList<>();	// 주 단위 날짜 목록

	public CalendarVO() {
	}

	public int getYear() {
		return year;
	}

	public void setYear(int year) {
		this.year = year;
	}

	public int getMonth() {
		return month;
	}

	public void setMonth(int month) {
		this.month = month;
	}

	public String getYm() {
		return ym;
	}

	public void setYm(String ym) {
		this.ym = ym;
	}

	public String getPrevYm() {
		return prevYm;
	}

	public void setPrevYm(String prevYm) {
		this.prevYm = prevYm;
	}

	public String getNextYm() {
		return nextYm;
	}

	public void setNextYm(String nextYm) {
		this.nextYm = nextYm;
	}

	public String getTodayYm() {
		return todayYm;
	}

	public void setTodayYm(String todayYm) {
		this.todayYm = todayYm;
	}

	public List<List<CalendarDayVO>> getWeeks() {
		return weeks;
	}

	public void setWeeks(List<List<CalendarDayVO>> weeks) {
		this.weeks = weeks;
	}

	@Override
	public String toString() {
		return "CalendarVO [year=" + year + ", month=" + month + ", ym=" + ym + ", prevYm=" + prevYm + ", nextYm=" + nextYm + ", todayYm=" + todayYm + ", weeks=" + weeks + "]";
	}

}
