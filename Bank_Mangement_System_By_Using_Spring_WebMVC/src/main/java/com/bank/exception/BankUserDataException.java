package com.bank.exception;

public class BankUserDataException extends RuntimeException {

	private String exceptionmsg;

	public BankUserDataException() {
		
	}

	public BankUserDataException(String exceptionmsg) {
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
		return "BankUserExceptionHandler [exceptionmsg=" + exceptionmsg + "]";
	}
	
}
