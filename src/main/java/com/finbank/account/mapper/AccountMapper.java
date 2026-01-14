package com.finbank.account.mapper;

import org.springframework.stereotype.Component;

import com.finbank.account.dto.AccountCreateRequest;
import com.finbank.account.dto.AccountResponse;
import com.finbank.account.entity.Account;

@Component
public class AccountMapper {
	
	public Account toEntity(AccountCreateRequest request) {
        return Account.builder()
                .accountHolderName(request.getAccountHolderName())
                .email(request.getEmail())
                .mobileNumber(request.getMobileNumber())
                .accountType(request.getAccountType())
                .balance(request.getBalance())
                .build();
    }
	
	public AccountResponse toResponse(Account account) {
        AccountResponse response = new AccountResponse();
        response.setId(account.getId());
        response.setAccountNumber(account.getAccountNumber());
        response.setAccountHolderName(account.getAccountHolderName());
        response.setEmail(account.getEmail());
        response.setMobileNumber(account.getMobileNumber());
        response.setAccountType(account.getAccountType());
        response.setStatus(account.getStatus());
        response.setBalance(account.getBalance());
        response.setCreatedAt(account.getCreatedAt());
        response.setUpdatedAt(account.getUpdatedAt());
        return response;
    }
	
	
}
