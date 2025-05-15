package basic;

public class primaryex {

	private String mobile;
	private String name;

	

	public String getName() {
		return name;
	}

	

	public void setName(String name) {
		this.name = name;
	}

	public String getMobile() {
		return mobile;
	}

	public void setMobile(String mobile) {
		this.mobile = mobile;
	}
	@Override
	public String toString() {
		return "primaryex [mobile=" + mobile + ", name=" + name + "]";
	}	

}
