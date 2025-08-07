package com.bank.DAO;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.bank.entity.BankUserDetails;
import com.bank.repository.BankUserRepository;
@Repository
public class BankUserDAO {
	
	@Autowired
	private BankUserRepository bankUserRepository;
	
	public  BankUserDetails insertBankUserDetails(BankUserDetails bankUserDetails) {
		return bankUserRepository.save(bankUserDetails);

	}
	public boolean selectUserDetails(int id) {
		return bankUserRepository.findById(id).isPresent();
	}
	
	public  List<BankUserDetails> selectAllBankUserDetails() {
	    List<BankUserDetails>  list=bankUserRepository.findAll();
	    return list;

	}
	public boolean removeUserObjectByUsingUser(int id) {
		bankUserRepository.deleteById(id);
		return true;
	}	
	public  BankUserDetails getUserObjectByUsingUserId(int id) {
		return bankUserRepository.findById(id).get();
	}
	
      public  BankUserDetails updateUserDetails(BankUserDetails bankUserDetails) {
    	  return bankUserRepository.save(bankUserDetails);
	}
      public List<BankUserDetails> getUserDetailsByUsingName(String name) {
		//Selection
    	  List<BankUserDetails> byName=bankUserRepository.findByNameOrGender(name,name);
    	  return byName;
	}
      public  BankUserDetails getUserDetailsByUsingEmailidAndMobileNumber(String emailid,long mobilenumber) {
    	 return  bankUserRepository.findByEmailidAndMobilenumber(emailid, mobilenumber);
	}
	public BankUserDetails getBankUserDetailsByUsingAccountnumber(int accountnumber) {
		return bankUserRepository.findByaccountnumber(accountnumber);
	}
	
}
