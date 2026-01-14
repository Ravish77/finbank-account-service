package com.finbank.account.repository;

import java.util.Optional;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import com.finbank.account.entity.Account;

public interface AccountRepository extends JpaRepository<Account, UUID>{
	
	Optional<Account> findByEmail(String email);
	
	Optional<Account> findByMobileNumber(String mobileNumber);
	
	boolean existsByEmail(String email);
	
	boolean existsByMobileNumber(String mobileNumber);
	
	boolean existsByAccountNumber(String accountNumber);
	
}
