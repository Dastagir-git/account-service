package com.example.account_service.globalExceptions;

import com.example.account_service.CustomizeException.AccountNotFoundException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class AccountExceptionHandler {

    @ExceptionHandler(AccountNotFoundException.class)
    public ResponseEntity<String> accountNotFound(AccountNotFoundException e){
       return new ResponseEntity<>("Account not found on this number", HttpStatus.NOT_FOUND);
    }

}
