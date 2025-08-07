package com.bank.exception;

import com.bank.entity.BankUserDetails;

public class InvalidAmountException extends RuntimeException{
	private String exceptionmsg;

	public InvalidAmountException() {
		
	}
	public InvalidAmountException(String exceptionmsg) {
		super();
		this.exceptionmsg = exceptionmsg;
	}

	public String getExceptionmsg() {
		return exceptionmsg;
	}

	public void setExceptionmsg(String exceptionmsg) {
		this.exceptionmsg = exceptionmsg;
	}
	@Override
	public String toString() {
		return "InvalidAmountException [exceptionmsg=" + exceptionmsg + "]";
	}
}
	
