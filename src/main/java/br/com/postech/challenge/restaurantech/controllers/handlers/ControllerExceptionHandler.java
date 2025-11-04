package br.com.postech.challenge.restaurantech.controllers.handlers;

import java.util.ArrayList;
import java.util.List;

import org.springframework.dao.DuplicateKeyException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import br.com.postech.challenge.restaurantech.dtos.ErrorMessageDTO;
import br.com.postech.challenge.restaurantech.dtos.ValidationErrorDTO;
import br.com.postech.challenge.restaurantech.services.exceptions.ResourceNotFoundException;

@RestControllerAdvice
public class ControllerExceptionHandler {
    
    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<ErrorMessageDTO> handlerResourceNotFoundException(ResourceNotFoundException e) {
        var status = HttpStatus.NOT_FOUND;
        return ResponseEntity.status(status.value()).body(new ErrorMessageDTO(e.getMessage(), status.value()));
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ValidationErrorDTO> handlerMethodArgumentNotValidException(MethodArgumentNotValidException e) {
        var status = HttpStatus.BAD_REQUEST;
        List<String> errors = new ArrayList<>();

        for (var error: e.getBindingResult().getFieldErrors()) {
            errors.add(error.getField() + ": " + error.getDefaultMessage());
        };
        
        return ResponseEntity.status(status.value()).body(new ValidationErrorDTO(errors, status.value()));
    }

    @ExceptionHandler(DuplicateKeyException.class)
    public ResponseEntity<ErrorMessageDTO> handlerDuplicateKeyException(DuplicateKeyException e) {
        var status = HttpStatus.BAD_REQUEST;
        String[] message = e.getRootCause().getMessage().split("\\.");

        int index = message.length - 1;
        String key = message[index].substring(0, 5);

        return ResponseEntity.status(status.value()).body(new ErrorMessageDTO("Este " + key + " já está sendo utilizado.", status.value()));
    }
}
