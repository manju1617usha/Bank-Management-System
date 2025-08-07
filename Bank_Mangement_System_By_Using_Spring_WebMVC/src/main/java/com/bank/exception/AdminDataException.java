package com.bank.exception;

public class AdminDataException  extends RuntimeException{
	
	private String exceptionmsg;
	
	public AdminDataException() {
		
	}

	public AdminDataException(String exceptionmsg) {
		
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
		return "AdminDataException [exceptionmsg=" + exceptionmsg + "]";
	}
	

}
