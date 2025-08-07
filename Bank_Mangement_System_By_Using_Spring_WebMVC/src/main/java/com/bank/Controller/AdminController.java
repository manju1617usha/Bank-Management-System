package com.bank.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import com.DTO.AdminDetailsDTO;
import com.bank.entity.AdminDetails;
import com.bank.service.AdminSerivce;
import com.DTO.AdminDetailsDTO;

@Controller
public class AdminController {
	
	@Autowired
	AdminSerivce adminService;
	@RequestMapping("/adminregistrationpage")
	public String adminRegistration() {
		return "AdminRegistration";
	}
	@RequestMapping("adminregistration")
	public void adminRegistrationRequest(AdminDetailsDTO adminDetailsDTO) {
		//System.out.println(adminDetailsDTO);
		adminService.adminRegistration(adminDetailsDTO);
	}
	@RequestMapping("/adminloginpage")
	public String adminLoginPage() {
		return "AdminLogin";
	}
	//@ResponseBody
	@RequestMapping("/adminloginrequest")
      public String adminLoginRequest( @RequestParam("id") int adminid) {
    	 if(adminService.adminLogin(adminid)) {
    		 //return "Login Sucessful";
    		 return "AdminOperations";
    	 }
		return null;	
	}
	@RequestMapping("/NewPassword")
	public String getUpdateDetails() {
		return "UpdateAdminPassword";
		
	}
	@ResponseBody
    @RequestMapping("/updatePassword")
	public 	String updateAdminDetailsByUsingId(AdminDetailsDTO adminDetailsDTO) {
    	AdminDetails adminDetails = adminService.updateAdminPasswordBYId(adminDetailsDTO);
    	return "Updated Password";
	}
}
