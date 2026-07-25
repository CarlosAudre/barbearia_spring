package barbearia.com.barbearia.security;

import barbearia.com.barbearia.exceptions.CatalogItemNotFoundException;
import barbearia.com.barbearia.exceptions.EmailAlreadyExistsException;
import barbearia.com.barbearia.exceptions.CatalogItemAlreadyExistsException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.servlet.mvc.method.annotation.ResponseEntityExceptionHandler;

@RestControllerAdvice
public class RestExceptionHandler extends ResponseEntityExceptionHandler {
    @ExceptionHandler(EmailAlreadyExistsException.class)
    private ResponseEntity<RestErrorMensage> EmailAlreadyExistsException(EmailAlreadyExistsException exception){
        RestErrorMensage response = new RestErrorMensage(HttpStatus.CONFLICT, exception.getMessage());
        return ResponseEntity.status(HttpStatus.CONFLICT).body(response);
    }

    @ExceptionHandler(CatalogItemAlreadyExistsException.class)
    private ResponseEntity<RestErrorMensage> CatalogItemAlreadyExistsException(CatalogItemAlreadyExistsException exeption){
        RestErrorMensage response = new RestErrorMensage(HttpStatus.CONFLICT, exeption.getMessage());
        return ResponseEntity.status(HttpStatus.CONFLICT).body(response);
    }

    @ExceptionHandler(CatalogItemNotFoundException.class)
    private ResponseEntity<RestErrorMensage> CatalogItemNotFoundException(CatalogItemNotFoundException exeption){
        RestErrorMensage response = new RestErrorMensage(HttpStatus.NOT_FOUND, exeption.getMessage());
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
    }
}
