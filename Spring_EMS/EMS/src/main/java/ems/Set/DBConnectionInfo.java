package ems.Set;

public class DBConnectionInfo {
	private String url;
	private String uId;
	private String uPw;
	
	
	
	public DBConnectionInfo() {
	}

	public DBConnectionInfo(String url, String uId, String uPw) {
		this.url = url;
		this.uId = uId;
		this.uPw = uPw;
	}
	
	public String getUrl() {
		return url;
	}
	public void setUrl(String url) {
		this.url = url;
	}
	public String getuId() {
		return uId;
	}
	public void setuId(String uId) {
		this.uId = uId;
	}
	public String getuPw() {
		return uPw;
	}
	public void setuPw(String uPw) {
		this.uPw = uPw;
	}
}
