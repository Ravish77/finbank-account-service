package com.finbank.account.service;

import java.util.List;
import java.util.UUID;

import com.finbank.account.dto.AccountCreateRequest;
import com.finbank.account.dto.AccountResponse;

public interface AccountService {
	
	AccountResponse createAccount(AccountCreateRequest request);
	
	AccountResponse getAccountById(UUID accountId);
	
	List<AccountResponse> getAllAccounts();
	
	AccountResponse updateAccount(UUID accountId,AccountCreateRequest request);
	
	void deleteAccount(UUID accountId);
	
}
