package com.bank.service;

import org.springframework.stereotype.Service;

import com.bank.DAO.TransactionDAO;
import com.bank.entity.TransactionDetails;
@Service
public class TransactionService {
	TransactionDAO transactionDAO ;
	
	public boolean  saveTransactionDetails(TransactionDetails TransactionDetails) {
		TransactionDetails details=transactionDAO.insertTransactionDetails(TransactionDetails);
		if(details!=null) {
			return false;
		}
		else
		{
		return true;
	    }
	}
}
