package com.accessGuard.exceptions;

import com.accessGuard.payloads.ErrorDto;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.context.request.WebRequest;

import java.util.Date;

@ControllerAdvice
public class ExceptionHandling {

    @ExceptionHandler(UserExitException.class)
    public ResponseEntity<ErrorDto>UserExitException(UserExitException exception, WebRequest request){
        ErrorDto errorDto = new ErrorDto();
        errorDto.setDate(new Date());
        errorDto.setMessage(exception.getMessage());
        errorDto.setRequest(request.getDescription(false));
        return new ResponseEntity<>(errorDto, HttpStatus.CONFLICT);
    }
    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorDto>handleGlobalException(Exception exception,WebRequest request){
        ErrorDto errorDto = new ErrorDto();
        errorDto.setDate(new Date());
        errorDto.setMessage(exception.getMessage());
        errorDto.setRequest(request.getDescription(false));
        return new ResponseEntity<>(errorDto,HttpStatus.INTERNAL_SERVER_ERROR);
    }
}
