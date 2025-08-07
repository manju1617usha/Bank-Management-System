package com.bank.service;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestMapping;

import com.DTO.BankUserDTO;
import com.bank.DAO.BankUserDAO;
import com.bank.entity.BankUserDetails;
import com.bank.entity.TransactionDetails;
import com.bank.exception.BankUserDataException;
import com.bank.exception.InvalidAmountException;

//Component
//-> It is the combination of @Component annotation
//-> It is used to specify the class is called as service class which used to data validation, user for writing business logic code
//-> It also used to make the class as component class
//-> It is used to create the bean of service class
//-> It is having class access’
@Service
public class BankUserService {
	@Autowired
	private BankUserDAO bankUserDAO;
	private TransactionService transactionService;
	
	public boolean userRegistrationData(BankUserDTO bankUserDTO) {
		
		if(bankUserDTO.getEmailid().contains("@gmail.com")) {
			
		}
		else {
		throw new BankUserDataException("Invlaid Emailid");
		}
		String aadhar =bankUserDTO.getAadharnumber()+"";
		if(aadhar.length()==12) {
			
		}
		else {
			throw new BankUserDataException("Invalid Aadhar Number");
		}
		if(bankUserDTO.getMobilenumber()>= 6000000000L && bankUserDTO.getMobilenumber()<=9999999999L) {

		}
		else{
			throw new BankUserDataException("Invalid Mobile Number");
		}
		BankUserDetails bankUserDetails=new BankUserDetails();
		bankUserDetails.setName(bankUserDTO.getName());
		bankUserDetails.setEmailid(bankUserDTO.getEmailid());
		bankUserDetails.setAadharnumber(bankUserDTO.getAadharnumber());
		bankUserDetails.setAmount(bankUserDTO.getAmount());
		bankUserDetails.setGender(bankUserDTO.getGender());
		bankUserDetails.setMobilenumber(bankUserDTO.getMobilenumber());
		bankUserDetails.setAmount(bankUserDTO.getAmount());
		bankUserDetails.setAddress(bankUserDTO.getAddress());
		bankUserDAO.insertBankUserDetails(bankUserDetails);
		System.out.println("Data Base Request:"+bankUserDetails);
		BankUserDetails userDetails =bankUserDAO.insertBankUserDetails(bankUserDetails);
		System.out.println("Data Base Request:"+userDetails);
		if(userDetails.getId()>0) {
			return true;
			
		}
		else {
			throw new BankUserDataException("server 500 ERROR");
		}
	}
	  public boolean userLogin(int id)
	  {
		  if(bankUserDAO.selectUserDetails(id)) 
		  {
			  return true;
			  
		  }
		  else 
		  {
			  throw new BankUserDataException("Invalid Id");
		  }
	 }
	  public List<BankUserDetails> getAllBankUserDetails() 
	  {
		  return bankUserDAO.selectAllBankUserDetails();
	   }
	  
	  public boolean deleteUserDetailsByUsingId(int id) {
		  return bankUserDAO.removeUserObjectByUsingUser(id);
	  }
	

	public BankUserDetails selectBankUserObjectByUsingId(int id) {
		return bankUserDAO.getUserObjectByUsingUserId(id);
	}
	
	public  BankUserDetails updateUserDetails(BankUserDTO  bankUserDTO) {
		BankUserDetails bankUserDetails=  bankUserDAO.getUserObjectByUsingUserId(bankUserDTO.getId());
		bankUserDetails.setName(bankUserDTO.getName());
		bankUserDetails.setEmailid(bankUserDTO.getEmailid());
		bankUserDetails.setAadharnumber(bankUserDTO.getAadharnumber());
		bankUserDetails.setAddress(bankUserDTO.getAddress());
		return bankUserDAO.updateUserDetails(bankUserDetails);
	}	
	public List<BankUserDetails> filterUserDetailsByUsingName(String name) {
		return bankUserDAO.getUserDetailsByUsingName(name);
	}
	public boolean userLogin(String emailid,long mobilenumber) {
		BankUserDetails bankUserDetails=bankUserDAO.getUserDetailsByUsingEmailidAndMobileNumber(emailid, mobilenumber);
		if(bankUserDetails!=null) {
			return true;
		}
		else {
			throw new  BankUserDataException("Invalid emailid and MobileNumber");
			
		}
	}
	public  boolean debit(double amount,int accountnumber) {
		BankUserDetails bankUserDetails=bankUserDAO.getBankUserDetailsByUsingAccountnumber(accountnumber);
		double databaseamount=bankUserDetails.getAmount();
		if(bankUserDetails!=null) 
		{
			if(amount<=databaseamount) 
			{
				double balanceamount=databaseamount-amount;
				bankUserDetails.setAmount(balanceamount);
				BankUserDetails userDetails =bankUserDAO.updateUserDetails(bankUserDetails);
				if(userDetails.getAmount()==bankUserDetails.getAmount())
				{
					TransactionDetails transactionDetails =new TransactionDetails();
					transactionDetails.setTransctiondate(LocalDate.now());
					transactionDetails.setTransactiontime(LocalTime.now());
					transactionDetails.setAccountnumber(accountnumber);
					transactionDetails.setTransactionamount(amount);
					transactionDetails.setTransactiontype("DEBIT");
					transactionDetails.setBalanceamount(balanceamount);
					boolean  details=transactionService.equals(transactionDetails);
					if(details) 
					{
						return true;
					}
					else
					{
						return false;
					}
				}
				else 
				{
					return false;
					//System.out.println("bankUserDetails");
				}	
			}
			else 
			{
				throw new BankUserDataException("Invalid BankUser Data");
			}
		}
		else
		{
			return false;
			 // throw new BankUserDataException("Invalid BankUser Data");
		}
		
	}
	public  void credit(double amount,int accountnumber) {
		BankUserDetails bankUserDetails=bankUserDAO.getBankUserDetailsByUsingAccountnumber(accountnumber);
		double databaseamount=bankUserDetails.getAmount();
		if(bankUserDetails!=null) {
			double balanceamount=databaseamount+amount;
			bankUserDetails.setAmount(balanceamount);
			BankUserDetails userDetails =bankUserDAO.updateUserDetails(bankUserDetails);
			if(userDetails.getAmount()==bankUserDetails.getAmount()) {
				System.out.println("Updated");
			}
			else {
				System.out.println("bankUserDetails");
			}
		}
	}
}

     























