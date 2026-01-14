package com.finbank.account.service.impl;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.finbank.account.dto.AccountCreateRequest;
import com.finbank.account.dto.AccountResponse;
import com.finbank.account.entity.Account;
import com.finbank.account.exception.DuplicateResourceException;
import com.finbank.account.exception.ResourceNotFoundException;
import com.finbank.account.mapper.AccountMapper;
import com.finbank.account.repository.AccountRepository;
import com.finbank.account.service.AccountService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class AccountServiceImpl implements AccountService {
	
	private final AccountRepository accountRepository;
	private final AccountMapper accountMapper;
	
	@Override
	public AccountResponse createAccount(AccountCreateRequest request) {
		
		if(accountRepository.existsByEmail(request.getEmail())) {
			throw new DuplicateResourceException("Email already exists");
		}
		if(accountRepository.existsByMobileNumber(request.getMobileNumber())) {
			throw new DuplicateResourceException("Mobile number already exists");
		}
		
		Account account = accountMapper.toEntity(request);
		account.setAccountNumber(generateAccountNumber());

	    Account savedAccount = accountRepository.save(account);

	    return accountMapper.toResponse(savedAccount);
		
	}

	@Override
    public AccountResponse getAccountById(UUID accountId) {
        Account account = accountRepository.findById(accountId)
                .orElseThrow(() -> new ResourceNotFoundException("Account not found"));

        return accountMapper.toResponse(account);
    }

    @Override
    public List<AccountResponse> getAllAccounts() {
        return accountRepository.findAll()
                .stream()
                .map(accountMapper::toResponse)
                .collect(Collectors.toList());
    }

    @Override
    public AccountResponse updateAccount(UUID accountId, AccountCreateRequest request) {

        Account account = accountRepository.findById(accountId)
                .orElseThrow(() -> new ResourceNotFoundException("Account not found"));

        // Update allowed fields only
        account.setAccountHolderName(request.getAccountHolderName());
        account.setEmail(request.getEmail());
        account.setMobileNumber(request.getMobileNumber());
        account.setAccountType(request.getAccountType());

        if (request.getBalance() != null) {
            account.setBalance(request.getBalance());
        }

        Account updatedAccount = accountRepository.save(account);

        return accountMapper.toResponse(updatedAccount);
    }

    @Override
    public void deleteAccount(UUID accountId) {
        Account account = accountRepository.findById(accountId)
                .orElseThrow(() -> new ResourceNotFoundException("Account not found"));

        // Soft delete
        account.setStatus(com.finbank.account.entity.AccountStatus.CLOSED);
        accountRepository.save(account);
    }

    private String generateAccountNumber() {
        return "FIN" + System.currentTimeMillis();
    }

	

}
