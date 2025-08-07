package com.bank.entity;

import java.time.LocalDate;
import java.time.LocalTime;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;

@Entity
public class TransactionDetails {
@Id
@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int transactionid;
	private LocalDate transctiondate;
	private LocalTime transactiontime;
	private double transactionamount;
	private double balanceamount;
	private int accountnumber;
	private String transactiontype;
	
	public TransactionDetails() {
		// TODO Auto-generated constructor stub
	}

	public TransactionDetails(int transactionid, LocalDate transctiondate, LocalTime transactiontime,
			double transactionamount, double balanceamount, int accountnumber, String transactiontype) {
		super();
		this.transactionid = transactionid;
		this.transctiondate = transctiondate;
		this.transactiontime = transactiontime;
		this.transactionamount = transactionamount;
		this.balanceamount = balanceamount;
		this.accountnumber = accountnumber;
		this.transactiontype = transactiontype;
	}

	public int getTransactionid() {
		return transactionid;
	}

	public void setTransactionid(int transactionid) {
		this.transactionid = transactionid;
	}

	public LocalDate getTransctiondate() {
		return transctiondate;
	}

	public void setTransctiondate(LocalDate transctiondate) {
		this.transctiondate = transctiondate;
	}

	public LocalTime getTransactiontime() {
		return transactiontime;
	}

	public void setTransactiontime(LocalTime transactiontime) {
		this.transactiontime = transactiontime;
	}

	public double getTransactionamount() {
		return transactionamount;
	}

	public void setTransactionamount(double transactionamount) {
		this.transactionamount = transactionamount;
	}

	public double getBalanceamount() {
		return balanceamount;
	}

	public void setBalanceamount(double balanceamount) {
		this.balanceamount = balanceamount;
	}

	public int getAccountnumber() {
		return accountnumber;
	}

	public void setAccountnumber(int accountnumber) {
		this.accountnumber = accountnumber;
	}

	public String getTransactiontype() {
		return transactiontype;
	}

	public void setTransactiontype(String transactiontype) {
		this.transactiontype = transactiontype;
	}

	@Override
	public String toString() {
		return "TransactionDetails [transactionid=" + transactionid + ", transctiondate=" + transctiondate
				+ ", transactiontime=" + transactiontime + ", transactionamount=" + transactionamount
				+ ", balanceamount=" + balanceamount + ", accountnumber=" + accountnumber + ", transactiontype="
				+ transactiontype + "]";
	}
	

}
