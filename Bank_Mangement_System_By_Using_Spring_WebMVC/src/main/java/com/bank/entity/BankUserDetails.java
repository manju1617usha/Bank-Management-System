package com.bank.entity;

import javax.annotation.Generated;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;

@Entity
public class BankUserDetails {
	
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private int id;
	private String name;
	private String emailid;
	private String gender;
	private String address;
	private String  ifsccode;
	private String  branch; 
	private long mobilenumber;
	private long aadharnumber;
	private double amount;
	private  int accountnumber;
	private  int pinnumber;
	
	public BankUserDetails() {
		// TODO Auto-generated constructor stub
	}
	
	public BankUserDetails(int id, String name, String emailid, String gender, String address, String ifsccode,
			String branch, long mobilenumber, long aadharnumber, double amount, int accountnumber, int pinnumber) {
		super();
		this.id = id;
		this.name = name;
		this.emailid = emailid;
		this.gender = gender;
		this.address = address;
		this.ifsccode = ifsccode;
		this.branch = branch;
		this.mobilenumber = mobilenumber;
		this.aadharnumber = aadharnumber;
		this.amount = amount;
		this.accountnumber = accountnumber;
		this.pinnumber = pinnumber;
	}
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getEmailid() {
		return emailid;
	}
	public void setEmailid(String emaild) {
		this.emailid = emaild;
	}
	public String getGender() {
		return gender;
	}
	public void setGender(String gender) {
		this.gender = gender;
	}
	public String getAddress() {
		return address;
	}
	public void setAddress(String address) {
		this.address = address;
	}
	public String getIfsccode() {
		return ifsccode;
	}
	public void setIfsccode(String ifsccode) {
		this.ifsccode = ifsccode;
	}
	public String getBranch() {
		return branch;
	}
	public void setBranch(String branch) {
		this.branch = branch;
	}
	public long getMobilenumber() {
		return mobilenumber;
	}
	public void setMobilenumber(long mobilenumber) {
		this.mobilenumber = mobilenumber;
	}
	public long getAadharnumber() {
		return aadharnumber;
	}
	public void setAadharnumber(long aadharnumber) {
		this.aadharnumber = aadharnumber;
	}
	public double getAmount() {
		return amount;
	}
	public void setAmount(double amount) {
		this.amount = amount;
	}
	public int getAccountnumber() {
		return accountnumber;
	}
	public void setAccountnumber(int accountnumber) {
		this.accountnumber = accountnumber;
	}
	public int getPinnumber() {
		return pinnumber;
	}
	public void setPinnumber(int pinnumber) {
		this.pinnumber = pinnumber;
	}

	@Override
	public String toString() {
		return "BankUserDetails [id=" + id + ", name=" + name + ", emailid=" + emailid + ", gender=" + gender
				+ ", address=" + address + ", ifsccode=" + ifsccode + ", branch=" + branch + ", mobilenumber="
				+ mobilenumber + ", aadharnumber=" + aadharnumber + ", amount=" + amount + ", accountnumber="
				+ accountnumber + ", pinnumber=" + pinnumber + "]";
	}

	
}
