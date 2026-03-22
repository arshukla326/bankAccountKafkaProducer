package com.example.demo.exceptions;

import com.example.demo.entities.ErrorMessageInfo;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GenericExceptions {

    @ExceptionHandler(AccountNotFoundException.class)
    public ResponseEntity<ErrorMessageInfo> handleAccountNotFound(
            AccountNotFoundException ex,
            HttpServletRequest request
    ){
        ErrorMessageInfo res = new ErrorMessageInfo(
                ex.getMessage(),
                HttpStatus.NOT_FOUND.value(),
                "Account Not Found",
                request.getRequestURI()
        );

        return new ResponseEntity<>(res,HttpStatus.NOT_FOUND);
    }

    @ExceptionHandler(AccountAlreadyThereException.class)
    public ResponseEntity<ErrorMessageInfo> handleAccountNotFound(
            AccountAlreadyThereException ex,
            HttpServletRequest request
    ){
        ErrorMessageInfo res = new ErrorMessageInfo(
                ex.getMessage(),
                HttpStatus.NOT_FOUND.value(),
                "Account Already There",
                request.getRequestURI()
        );

        return new ResponseEntity<>(res,HttpStatus.NOT_FOUND);
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorMessageInfo> handleException(
            Exception ex,
            HttpServletRequest request
    ){
        ErrorMessageInfo res = new ErrorMessageInfo(
                ex.getMessage(),
                HttpStatus.INTERNAL_SERVER_ERROR.value(),
                "Internal Server Error",
                request.getRequestURI()
        );

        return new ResponseEntity<>(res,HttpStatus.INTERNAL_SERVER_ERROR);
    }


}
