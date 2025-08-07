package com.bank.DAO;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.bank.entity.TransactionDetails;
import com.bank.repository.TransactionRepository;
@Repository
public class TransactionDAO {
@Autowired
	private TransactionRepository  transactionRepository ;
    public TransactionDetails insertTransactionDetails(TransactionDetails transactionDetails) {
	return transactionRepository.save(transactionDetails);
   }
}
