package com.bank.DAO;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.bank.entity.AdminDetails;
import com.bank.repository.AdminRepository;

@Repository
public class AdminDAO {
	
	@Autowired
	 private  AdminRepository  adminRepository;
	
	public AdminDetails insertAdminUserDetails(AdminDetails adminDetails) {
		return  adminRepository.save(adminDetails);
	}
	
	public boolean selectAdminDetailsByUsingId(int id) {
    //selection
	   //Optional<AdminDetails>adminDetails=adminRepository.findById(id);
	  // return adminDetails.isPresent();	
		return adminRepository.findById(id).isPresent();
		
	}
    public  AdminDetails selectByUsingId(int id) {
    	return adminRepository.findById(id).get();
	} 
     public AdminDetails updateAdminDetailsBYId(AdminDetails  adminDetailS) {
    	 return adminRepository.save(adminDetailS);
     }
}