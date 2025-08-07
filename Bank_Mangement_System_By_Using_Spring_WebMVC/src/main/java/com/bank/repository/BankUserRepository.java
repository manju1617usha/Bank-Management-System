package com.bank.repository;
import com.bank.entity.BankUserDetails;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;


public interface BankUserRepository  extends JpaRepository<BankUserDetails,Integer> {
	
	List<BankUserDetails>findByName(String name);
	List<BankUserDetails>findByNameOrGender(String name,String gender);
	
	
	BankUserDetails findByEmailidAndMobilenumber(String emailid, long mobilenumber);
	
	BankUserDetails findByaccountnumber(int accountnumber);
}
