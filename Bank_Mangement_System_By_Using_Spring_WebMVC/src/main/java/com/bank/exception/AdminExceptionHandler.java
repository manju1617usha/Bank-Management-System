package com.bank.exception;

import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseBody;

@ControllerAdvice
public class AdminExceptionHandler {
	
	//@ResponseBody
	@ExceptionHandler(AdminDataException.class)
	public  String adminExceptionHandler(AdminDataException ad,Model model) {
		String exceptionmsg=ad.getExceptionmsg();
		model.addAttribute("adminexceptionmsg", exceptionmsg);
		System.out.println(" AdminExceptionHandler");
		//return "AdminRegistration";	
		return "AdminLogin";
	}
	
	
	
}
