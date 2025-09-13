package com.bitnbyte.bitnbyte.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(value = HttpStatus.CONFLICT)
public class categoryAlreadyExistException extends RuntimeException{

    public categoryAlreadyExistException(String message){
        super(message);
    }
}
