package com.DTO;

public class AdminDetailsDTO {
	
	private int id;
	private String emailid;
	private String password;
	private String role;
	
	public AdminDetailsDTO() {
		// TODO Auto-generated constructor stub
	}
	public AdminDetailsDTO(int id, String emailid, String password, String role) {
		super();
		this.id = id;
		this.emailid = emailid;
		this.password = password;
		this.role = role;
	}
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getEmailid() {
		return emailid;
	}


	public void setEmailid(String emailid) {
		this.emailid = emailid;
	}


	public String getPassword() {
		return password;
	}


	public void setPassword(String password) {
		this.password = password;
	}


	public String getRole() {
		return role;
	}
	public void setRole(String role) {
		this.role = role;
	}
	@Override
	public String toString() {
		return "AdminDetails [id=" + id + ", emailid=" + emailid + ", password=" + password + ", role=" + role + "]";
	}
	
}
