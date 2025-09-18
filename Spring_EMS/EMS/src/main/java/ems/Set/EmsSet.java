package ems.Set;

public class EmsSet {
	String sNo;
	String sName;
	int sAge;
	String sGender;
	String sMajor;
	
	
	public EmsSet(String sNo, String sName, int sAge, String sGender, String sMajor) {
		this.sNo = sNo;
		this.sName = sName;
		this.sAge = sAge;
		this.sGender = sGender;
		this.sMajor = sMajor;
	}
	public EmsSet(String sNo) {
		this.sNo = sNo;
	}
	public EmsSet() {

	}
	public String getsNo() {
		return sNo;
	}
	public void setsNo(String sNo) {
		this.sNo = sNo;
	}
	public String getsName() {
		return sName;
	}
	public void setsName(String sName) {
		this.sName = sName;
	}
	public int getsAge() {
		return sAge;
	}
	public void setsAge(int sAge) {
		this.sAge = sAge;
	}
	public String getsGender() {
		return sGender;
	}
	public void setsGender(String sGender) {
		this.sGender = sGender;
	}
	public String getsMajor() {
		return sMajor;
	}
	public void setsMajor(String sMajor) {
		this.sMajor = sMajor;
	}
	
	
	
}
