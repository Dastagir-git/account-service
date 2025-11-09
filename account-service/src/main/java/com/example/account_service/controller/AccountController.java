package com.example.account_service.controller;

import com.example.account_service.model.AccountDto;
import com.example.account_service.service.AccountService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/Account")
public class AccountController {

    //for test
    @Autowired
    AccountService accountService;
    @PostMapping("/saveAccount")
    public ResponseEntity<String> saveAccount(@RequestBody AccountDto accountDto){
       return accountService.saveAccountService(accountDto);
    }

    @GetMapping("/getAccount/{accNo}")
    public ResponseEntity<AccountDto> getAccount(@PathVariable long accNo){
        return accountService.getAccountService(accNo);
    }

    @PutMapping("/accountStatus/{accNo}")
    public ResponseEntity<String> accountStatus(@PathVariable long accNo,@RequestParam("status") String status){
       ResponseEntity<AccountDto> responseEntity= accountService.getAccountService(accNo);

       if(status.equals("Activate")){
           responseEntity.getBody().setStatus("Activate");
           accountService.saveAccountService(responseEntity.getBody());
           return ResponseEntity.ok("Account Activated");
       }
       else if(status.equals("Deactivate")){
           responseEntity.getBody().setStatus("Deactivate");
           accountService.saveAccountService(responseEntity.getBody());
           return new ResponseEntity("Account Deactivated", HttpStatus.OK);
       }
       else {
           return ResponseEntity.ok("Please check URL and status value should be like this(Activate or Deactivate)");
       }


    }
    @DeleteMapping("/deleteAccount/{accNo}")
    public ResponseEntity<String> deleteAccount(@PathVariable long accNo){
        return accountService.deleteAccountService(accNo);

    }



}
