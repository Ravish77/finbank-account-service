package com.finbank.account.controller;

import java.util.List;
import java.util.UUID;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.finbank.account.dto.AccountCreateRequest;
import com.finbank.account.dto.AccountResponse;
import com.finbank.account.service.AccountService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/accounts")
@RequiredArgsConstructor
public class AccountController {
	
	private final AccountService accountService;
	
	@PostMapping
	public ResponseEntity<AccountResponse> createAccount(
			@Valid @RequestBody AccountCreateRequest request){
		
		AccountResponse response = accountService.createAccount(request);
		return ResponseEntity.status(HttpStatus.CREATED).body(response);
		
	}
	
	@GetMapping
	public ResponseEntity<List<AccountResponse>> getAllAccounts(){
		
		List<AccountResponse> response = accountService.getAllAccounts();
		return ResponseEntity.status(HttpStatus.OK).body(response);
		
	}
	
	@GetMapping("/{id}")
	public ResponseEntity<AccountResponse> getAccountById(@PathVariable UUID id){
		
		AccountResponse response = accountService.getAccountById(id);
		return ResponseEntity.status(HttpStatus.OK).body(response);
		
	}
	
	
	@PatchMapping("/{id}")
	public ResponseEntity<AccountResponse> updateAccount(
			@PathVariable UUID id, @RequestBody AccountCreateRequest request){
		
		AccountResponse response = accountService.updateAccount(id, request);
		return ResponseEntity.status(HttpStatus.OK).body(response);
		
	}
	
	
	@DeleteMapping("/{id}")
	public ResponseEntity<String> deleteAccount(@PathVariable UUID id){
		
		accountService.deleteAccount(id);
		return ResponseEntity.status(HttpStatus.NO_CONTENT).body("Account closed sucessfully");
		
	}
	
	
}
