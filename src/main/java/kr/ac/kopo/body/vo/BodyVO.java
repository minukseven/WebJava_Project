package kr.ac.kopo.body.vo;

public class BodyVO {

	private int no;	// 눈바디 기록 번호
	private String memberId;	// 기록한 회원 아이디
	private String bodyDate;	// 기록 날짜 (yyyy-MM-dd)
	private double weight;	// 체중(kg), 0이면 미입력
	private String memo;	// 메모
	private String imageName;	// 눈바디 이미지 파일명

	public BodyVO() {
	}

	public int getNo() {
		return no;
	}

	public void setNo(int no) {
		this.no = no;
	}

	public String getMemberId() {
		return memberId;
	}

	public void setMemberId(String memberId) {
		this.memberId = memberId;
	}

	public String getBodyDate() {
		return bodyDate;
	}

	public void setBodyDate(String bodyDate) {
		this.bodyDate = bodyDate;
	}

	public double getWeight() {
		return weight;
	}

	public void setWeight(double weight) {
		this.weight = weight;
	}

	public String getMemo() {
		return memo;
	}

	public void setMemo(String memo) {
		this.memo = memo;
	}

	public String getImageName() {
		return imageName;
	}

	public void setImageName(String imageName) {
		this.imageName = imageName;
	}

	@Override
	public String toString() {
		return "BodyVO [no=" + no + ", memberId=" + memberId + ", bodyDate=" + bodyDate + ", weight=" + weight + ", memo=" + memo + ", imageName=" + imageName + "]";
	}

}
