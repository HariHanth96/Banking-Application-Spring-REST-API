package com.practice.ServiceImpl;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.practice.Entity.Account;
import com.practice.Repository.AccountRepository;
import com.practice.Service.AccountService;

@Service
public class AccountServiceImpl implements AccountService{
	
	@Autowired
	private AccountRepository accountRepo;
	
	@Override
	public Account createAccount(Account account) {
		return accountRepo.save(account);
	}

	@Override
	public Account getAccount(long id) {
		Optional<Account> account=accountRepo.findById(id);
		if(account.isPresent()) {
			return account.get();
		}
		throw new RuntimeException("Account Doesnot Exists");
	}

	@Override
	public Account deposit(long id, double amount) {
		Optional<Account> acc=accountRepo.findById(id);
		if(acc.isPresent()) {
			Account account=acc.get();
			if(amount<0) {
				throw new RuntimeException("Invalid Amount: "+amount);
			}
			account.setAccountBalance(account.getAccountBalance()+amount);
			return accountRepo.save(account);
		}
		throw new RuntimeException("Account Doesnot Exists");
		
	}

	@Override
	public Account withdraw(long id, double amount) {
		Optional<Account> acc=accountRepo.findById(id);
		if(acc.isPresent()) {
			Account account=acc.get();
			if(account.getAccountBalance()<amount) {
				throw new RuntimeException("Insufficient Balance");
			}
			account.setAccountBalance(account.getAccountBalance()-amount);
			return accountRepo.save(account);
		}
		throw new RuntimeException("Account Doesn't Exists");
	}

	@Override
	public List<Account> getAllAccounts() {
		return accountRepo.findAll();
	}

	@Override
	public void deleteAccount(long id) {
		if(accountRepo.findById(id).isPresent()) {
			accountRepo.deleteById(id);
			return;
		}
		throw new RuntimeException("Account not found");
		
	}

}
