package com.practice.Controller;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.practice.Entity.Account;
import com.practice.Service.AccountService;

@RestController
@RequestMapping("/accounts")
public class AccountController {
	
	@Autowired
	private AccountService accountServe;
	
	@PostMapping("/create")
	public ResponseEntity<Account> addAccount(@RequestBody Account account){
		return new ResponseEntity<Account>(accountServe.createAccount(account),HttpStatus.CREATED);
	}
	
	@GetMapping("/view/{id}")
	public ResponseEntity<Account> findAccount(@PathVariable long id){
		return new ResponseEntity<Account>(accountServe.getAccount(id),HttpStatus.FOUND);
	}
	
	@PutMapping("/deposit")
	public ResponseEntity<Account> depositMoney(@RequestParam("id") long id,@RequestBody Map<String,Double> amount){
		return new ResponseEntity<Account>(accountServe.deposit(id, amount.get("Money")),HttpStatus.OK);
	}
	
	@PutMapping("/withdraw/{id}")
	public ResponseEntity<Account> withdrawMoney(@PathVariable long id,@RequestBody Map<String,Double> amount){
		return new ResponseEntity<Account>(accountServe.withdraw(id, amount.get("Money")),HttpStatus.OK);
	}
	
	@GetMapping("/viewAll")
	public ResponseEntity<List<Account>> findAllAccounts(){
		return new ResponseEntity<List<Account>>(accountServe.getAllAccounts(),HttpStatus.MULTI_STATUS);
	}
	
	@DeleteMapping("/delete/{id}")
	public ResponseEntity<String> deleteAccount(@PathVariable long id) {
		accountServe.deleteAccount(id);
		return new ResponseEntity<String>("Deleted Successfully",HttpStatus.GONE);
	}
}
