package com.bank.config;
import org.springframework.web.servlet.support.AbstractAnnotationConfigDispatcherServletInitializer;


public class BankFrontEndController  extends AbstractAnnotationConfigDispatcherServletInitializer{
	
	@Override
	protected Class<?>[] getRootConfigClasses() {
		// TODO Auto-generated method stub
		return null;
	}
	
	@Override
	protected Class<?>[] getServletConfigClasses() {
		Class springconfig []= {BankConfig.class};
		return  springconfig;
	}
	
	@Override
	protected String[] getServletMappings() {
		String[] mapping = {"/bank/*"};
		return mapping;
	}
}



