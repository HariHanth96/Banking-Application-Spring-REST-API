package com.practice.Service;

import java.util.List;

import com.practice.Entity.Account;

public interface AccountService {
	
	Account createAccount(Account account);
	
	Account getAccount(long id);
	
	Account deposit(long id,double amount);
	
	Account withdraw(long id,double amount);
	
	List<Account> getAllAccounts();
	
	void  deleteAccount(long id);
}
