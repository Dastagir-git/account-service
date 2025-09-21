package com.example.account_service.service;

import com.example.account_service.CustomizeException.AccountNotFoundException;
import com.example.account_service.model.AccountDto;
import com.example.account_service.repository.AccountRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class AccountService {

    @Autowired
    AccountRepo accountRepo;

    public ResponseEntity<String> saveAccountService(AccountDto accountDto){
        accountRepo.save(accountDto);
        return ResponseEntity.ok("Account Created");
    }

    public ResponseEntity<AccountDto> getAccountService(long accNo){
       Optional<AccountDto> accountDto = accountRepo.findById(accNo);

       if(accountDto.isPresent()){
           return ResponseEntity.ok(accountDto.get());
       }
       else {
           throw new AccountNotFoundException();
       }

    }

    public ResponseEntity<String> deleteAccountService(long accNo){
        accountRepo.deleteById(accNo);

        return ResponseEntity.ok("Account deleted");
    }
}
