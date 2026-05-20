package com.ShiMK.tickets.controllers;

import com.ShiMK.tickets.domain.dtos.ErrorDto;
import com.ShiMK.tickets.exceptions.EventNotFoundException;
import com.ShiMK.tickets.exceptions.EventUpdateException;
import com.ShiMK.tickets.exceptions.TicketTypeNotFoundException;
import com.ShiMK.tickets.exceptions.UserNotFoundException;
import lombok.extern.slf4j.Slf4j;
import org.hibernate.exception.ConstraintViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice // tell the spring container to look over here exception handling when error occurs in Controller
@Slf4j // easy access to logger
public class GlobalExceptionHandler{


    // occurs when you try to perform a database operation that breaks one of the rules (constraints) defined on your database tables
    @ExceptionHandler(UserNotFoundException.class)
    public ResponseEntity<ErrorDto> UserNotFoundException(
            UserNotFoundException userNotFoundException
    ){
        {
            log.error("Caught user not found exception: ", userNotFoundException);
            ErrorDto errorDto = new ErrorDto();
            errorDto.setError("User Not Found");
            return new ResponseEntity<>(errorDto, HttpStatus.BAD_REQUEST);
        }
    }

    @ExceptionHandler(EventUpdateException.class)
    public ResponseEntity<ErrorDto> EventUpdateException(
            EventUpdateException eventUpdateException
    ){
        {
            log.error("Caught event not found exception: ", eventUpdateException);
            ErrorDto errorDto = new ErrorDto();
            errorDto.setError("Unable to update event");
            return new ResponseEntity<>(errorDto, HttpStatus.BAD_REQUEST);
        }
    }

    @ExceptionHandler(EventNotFoundException.class)
    public ResponseEntity<ErrorDto> EventNotFoundException(
            EventNotFoundException eventNotFoundException
    ){
        {
            log.error("Caught event not found exception: ", eventNotFoundException);
            ErrorDto errorDto = new ErrorDto();
            errorDto.setError("Event Not Found");
            return new ResponseEntity<>(errorDto, HttpStatus.BAD_REQUEST);
        }
    }

    @ExceptionHandler(TicketTypeNotFoundException.class)
    public ResponseEntity<ErrorDto> TicketTypeNotFoundException(
            TicketTypeNotFoundException ticketTypeNotFoundException
    ){
        {
            log.error("Caught ticket type not found exception: ", ticketTypeNotFoundException);
            ErrorDto errorDto = new ErrorDto();
            errorDto.setError("Ticket type Not Found");
            return new ResponseEntity<>(errorDto, HttpStatus.BAD_REQUEST);
        }
    }



    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ErrorDto> HandleMethodArgumentNotValidException(
            MethodArgumentNotValidException methodArgumentNotValidException
    ){
        log.error("Caught method argument not valid exception: ", methodArgumentNotValidException);
        ErrorDto errorDto = new ErrorDto();
        errorDto.setError("An error has occurred");
        return new ResponseEntity<>(errorDto, HttpStatus.BAD_REQUEST);
    }


    @ExceptionHandler(ConstraintViolationException.class)
    public ResponseEntity<ErrorDto> HandleConstraintViolation(
            ConstraintViolationException constraintViolationException
    ){
        log.error("Caught constraint violation exception: ", constraintViolationException);
        ErrorDto errorDto = new ErrorDto();
        errorDto.setError("An error has occurred");
        return new ResponseEntity<>(errorDto, HttpStatus.BAD_REQUEST);
    }


    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorDto> handleException(Exception exception){
        log.error("Caught Exception: ", exception);
        ErrorDto errorDto = new ErrorDto();
        errorDto.setError("An unknown error has  occurred");
        return new ResponseEntity<>(errorDto, HttpStatus.INTERNAL_SERVER_ERROR);
    }

}
