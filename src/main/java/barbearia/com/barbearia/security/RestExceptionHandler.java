package barbearia.com.barbearia.security;

import barbearia.com.barbearia.exceptions.*;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.servlet.mvc.method.annotation.ResponseEntityExceptionHandler;

@RestControllerAdvice
public class RestExceptionHandler extends ResponseEntityExceptionHandler {
    @ExceptionHandler(EmailAlreadyExistsException.class)
    private ResponseEntity<RestErrorMessage> EmailAlreadyExistsException(EmailAlreadyExistsException exception){
        RestErrorMessage response = new RestErrorMessage(HttpStatus.CONFLICT, exception.getMessage());
        return ResponseEntity.status(HttpStatus.CONFLICT).body(response);
    }

    @ExceptionHandler(CatalogItemAlreadyExistsException.class)
    private ResponseEntity<RestErrorMessage> CatalogItemAlreadyExistsException(CatalogItemAlreadyExistsException exeption){
        RestErrorMessage response = new RestErrorMessage(HttpStatus.CONFLICT, exeption.getMessage());
        return ResponseEntity.status(HttpStatus.CONFLICT).body(response);
    }

    @ExceptionHandler(CatalogItemNotFoundException.class)
    private ResponseEntity<RestErrorMessage> CatalogItemNotFoundException(CatalogItemNotFoundException exeption){
        RestErrorMessage response = new RestErrorMessage(HttpStatus.NOT_FOUND, exeption.getMessage());
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
    }

    @ExceptionHandler(AppointmentNotFoundException.class)
    private ResponseEntity<RestErrorMessage> AppointmentNotFoundException(AppointmentNotFoundException exception){
        RestErrorMessage response = new RestErrorMessage(HttpStatus.NOT_FOUND, exception.getMessage());
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
    }

    @ExceptionHandler(InvalidAppointmentStatusException.class)
    private ResponseEntity<RestErrorMessage> InvalidAppointmentStatusException(InvalidAppointmentStatusException exception){
        RestErrorMessage response = new RestErrorMessage(HttpStatus.CONFLICT, exception.getMessage());
        return ResponseEntity.status(HttpStatus.CONFLICT).body(response);
    }
}
