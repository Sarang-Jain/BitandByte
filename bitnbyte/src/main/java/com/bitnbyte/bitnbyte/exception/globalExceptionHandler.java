package com.bitnbyte.bitnbyte.exception;


import com.bitnbyte.bitnbyte.dto.exceptionResponseDTO;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.context.request.WebRequest;

import java.time.LocalDateTime;

@ControllerAdvice
public class globalExceptionHandler {

//    @ExceptionHandler(categoryAlreadyExistException.class)
//    public ResponseEntity<String> handelcategoryAlreadyExistException(categoryAlreadyExistException ex){
//        return new ResponseEntity<>(ex.getMessage(), HttpStatus.CONFLICT);
//    }

    @ExceptionHandler(categoryAlreadyExistException.class)
    public ResponseEntity<exceptionResponseDTO> handelcategoryAlreadyExistException(categoryAlreadyExistException ex, WebRequest webrequest){
        exceptionResponseDTO excetiondto= new exceptionResponseDTO(webrequest.getDescription(false),
                HttpStatus.CONFLICT,
                ex.getMessage(),
                LocalDateTime.now());

        return new ResponseEntity<>(excetiondto, HttpStatus.CONFLICT);
    }

//    @ExceptionHandler(categoryNotFoundException.class)
//    public ResponseEntity<String> handelcategoryNotFoundException(categoryNotFoundException ex){
//        return new ResponseEntity<>(ex.getMessage(),HttpStatus.NOT_FOUND);
//    }


    @ExceptionHandler(categoryNotFoundException.class)
    public ResponseEntity<?> handelcategoryNotFoundException(categoryNotFoundException ex, WebRequest webrequest){
        exceptionResponseDTO exceptionresponse=new exceptionResponseDTO(webrequest.getDescription(false),
                HttpStatus.NOT_FOUND,
                ex.getMessage(),
                LocalDateTime.now());

        return new ResponseEntity<>(exceptionresponse,HttpStatus.NOT_FOUND);
    }

    //Thids will handel any exceptions part from mentioned ones//
    @ExceptionHandler(Exception.class)
    public ResponseEntity<?> handelcategoryNotFoundException(Exception ex, WebRequest webrequest){
        exceptionResponseDTO exceptionresponse=new exceptionResponseDTO(webrequest.getDescription(false),
                HttpStatus.INTERNAL_SERVER_ERROR,
                ex.getMessage(),
                LocalDateTime.now());

        return new ResponseEntity<>(exceptionresponse,HttpStatus.INTERNAL_SERVER_ERROR);
    }
}
