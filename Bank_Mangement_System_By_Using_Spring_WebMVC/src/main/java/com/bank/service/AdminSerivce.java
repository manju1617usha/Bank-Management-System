package com.bank.service;

import org.apache.tomcat.jni.PasswordCallback;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.DTO.AdminDetailsDTO;
import com.bank.DAO.AdminDAO;
import com.bank.entity.AdminDetails;
import com.bank.exception.AdminDataException;
import com.bank.exception.BankUserDataException;

@Service
public class AdminSerivce {
	
	@Autowired
	private AdminDAO adminDAO;
	
	public  boolean adminRegistration(AdminDetailsDTO adminDetailsDTO)
	{
		if(adminDetailsDTO.getEmailid().contains("@gmail.com")) {
			
		}
		else 
		{
			throw new AdminDataException("Invalid Emailid");
		}
		
		if(adminDetailsDTO.getPassword().length()==4) {
			
		}
		else 
		{
			throw new  AdminDataException("Invalid Aadhar Number");
		}
		AdminDetails adminDetails =new  AdminDetails();
		adminDetails.setEmail(adminDetailsDTO.getEmailid());
		adminDetails.setPassword(adminDetailsDTO.getPassword());
		adminDetails.setRole(adminDetailsDTO.getRole());
		adminDAO.insertAdminUserDetails(adminDetails);
		System.out.println("Data Base Request:"+adminDetails);
		AdminDetails adminUserDetails =adminDAO.insertAdminUserDetails(adminDetails);
		System.out.println("Data Base Request:"+adminDetails);
		if(adminUserDetails.getId()>0) {
			return true;
			
		}
		else {
			throw new BankUserDataException("server 500 ERROR");
		}	
	}
	public  boolean adminLogin(int id) {
		 if( adminDAO.selectAdminDetailsByUsingId(id)) {
			  return true;
		  }
		  else {
			  throw new AdminDataException("Invalid id") ;  
		  }
	}
	
	public AdminDetails updateAdminPasswordBYId(AdminDetailsDTO adminDetailsDTO) {
		AdminDetails adminDetails= adminDAO.selectByUsingId(adminDetailsDTO.getId());
		adminDetails.setPassword(adminDetailsDTO.getPassword());
		return adminDAO.updateAdminDetailsBYId(adminDetails);
	}
}
