package com.bank.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import com.DTO.BankUserDTO;
import com.bank.entity.BankUserDetails;
import com.bank.service.BankUserService;

@Controller
public class BankController {
	@Autowired
	private BankUserService bankservice;
	
	@RequestMapping("/regpage")
	public String userRegistrationPage() {
		return "UserRegistration";
		
	}
	//@ResponseBody
	@RequestMapping("/regdetails")
	public String userRegistration(BankUserDTO bankuserDTO)
	{
		if(bankservice.userRegistrationData(bankuserDTO))
		{
			return "UserLogin";
		}
		return null;
	}
		//return "<center><h2>Registration Sucessful</h2></center>";
	
	@RequestMapping("/userLoginPage")
	public String UserLogin() 
	{ 
		return "UserLogin";
	}
	
	@ResponseBody
	@RequestMapping("/userLoginRequest")
	public String userLoginRequest(@RequestParam("id") int id) 
	{
		if(bankservice.userLogin(id)) 
		{
			//return "Login Sucessful";
			return "AdminOperations";
   	     }
		return null;
	}
	@RequestMapping("/getalluserdetails")
	public String getAllBankUserDetails(Model model) {
		List<BankUserDetails> allBankUserDetails=bankservice.getAllBankUserDetails();
		System.out.println(allBankUserDetails);
		model.addAttribute("allBankUserDetails",allBankUserDetails);
		return "AllBankUserDetails";
	}	
	@RequestMapping("/deleteuserbyid")
	public String deleteUserRequest(@RequestParam("id")int id) {
		System.out.println(id);
		boolean usingId=bankservice.deleteUserDetailsByUsingId(id);
		if(usingId) {
			return "redirect:/bank/getalluserdetails";
		}
		return null;
	}
	@RequestMapping("/getupdateDetails")
	public  String getUpdateRequestDeatails(int id,Model model) {
		BankUserDetails bankUserDetails =bankservice.selectBankUserObjectByUsingId(id);
		model.addAttribute("bankUserDetails",bankUserDetails);
		//System.out.println(bankUserDetails);
	    return "UpdateUserProfile";      	
	}
	@RequestMapping("/updatuser")
	public String updateuserDetails(BankUserDTO bankUserDTO) {
		BankUserDetails bankUserDetails=bankservice.updateUserDetails(bankUserDTO);
		System.out.println(bankUserDetails);
		return "redirect:/bank/getalluserdetails";
	}
	@RequestMapping("/filteruserbyusingname")
	public  String filterUserDetailsByUsingNameRequest(String username,Model model) {
		List<BankUserDetails> usingName=bankservice.filterUserDetailsByUsingName(username);
		System.out.println(usingName);
		model.addAttribute("allBankUserDetails",usingName);
		return "AllBankUserDetails";
	}
	@RequestMapping("/loginpage")
	public  String userLoginPage() {
		return "Login";
	}
	@RequestMapping("/userLogin")
	public String userLoginRequest(String emailid,long mobilenumber ) {
		if(bankservice.userLogin(emailid,mobilenumber )) {
			return "UserOperations";	
		}
		else {
			return null;
		}
	}
	@RequestMapping("/creditPage")
	public String creditPage() {
		return "credit";
	}
	@RequestMapping("/DebitPage")
	public String debitPage() {
		return "Debit";
	}
	@RequestMapping("/checkBalance")
	public  String checkBalance() {
		return "CheckBalance";

	}
	@RequestMapping("/CheckStatementPage")
	public String checkStatementPage() {
		return "CheckStatement";
	}
	@RequestMapping("/ChangePinPage")
	public String changePIN() {
		return "ChangePin";
	}
	@RequestMapping("/closeAccountPage")
	public String closeAccountPage() {
		return "CloseAccount";
	}
	@RequestMapping("/debitrequest")
	public  String debitRequest(double amount,int accountnumber) {
		if(bankservice.debit(amount, accountnumber)) {
			return "UserOperations";
		}
		return null;
	}
}
	
	
	

