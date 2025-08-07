package com.bank.exception;

import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseBody;
//@ControllerAdvice is the combination of @Component Annotation
//-> It is used to specify the class is Global exception handler OR
//-> The class is ready to handle the exception which are generated in the application
//-> It is having method access’
@ControllerAdvice
public class BankUserExceptionHandler {
	
	//@ExceptionHandler is used to specify which class exception is going to be handled
    // -> It is having method access’
	
	
//	/Model is the Interface which is used to send the data as a response on the web page  
//	-> addAttribute() method is used to set the values in the model interface object  
//	  -> It is the non static, two argument, Overloaded method  
//	  Syntax :- addAttribute(String name, Object value);  
//	  -> For the first argument provide the reference variable and second argument is value which is to be stored  
//
//	-> To get the value from the Model object we need to make use of getAttribute Method  
//	  -> It is the non static method which is present in the HttpServletRequest interface  
//	  -> It argument method which can take String name as an argument  
//	  -> It is a return type method which can return the Object class  
//
//	To write the business logic java code on the jsp page we make use of Scriptlet tag  
//	  Syntax :- <% write the business logic java code %>  
//
//	To print the java code on the jsp page we make use of Expression tag  
//	  Syntax :- <%= Provide the java code which should be printed on the page %>
	
	//@ResponseBody
	@ExceptionHandler(BankUserDataException.class)
	public String bankUserExecptionHandler(BankUserDataException bd,Model model) {
		String exceptionmsg=bd.getExceptionmsg();
		model.addAttribute("exceptionmsg", exceptionmsg);
		System.out.println(" BankUserExceptionHandler");
		//return exceptionmsg;
		//return "UserRegistration";
		return "UserLogin";
		
	}
}
