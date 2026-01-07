package com.example.todoapp.exceptions.handler;

import com.example.todoapp.exceptions.errors.CustomError;
import com.example.todoapp.exceptions.domain.DatabaseException;
import com.example.todoapp.exceptions.domain.ResourceNotFoundException;
import com.example.todoapp.exceptions.errors.ErrorType;
import com.example.todoapp.exceptions.errors.FieldViolation;
import com.example.todoapp.utils.validations.models.ValidationError;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ProblemDetail;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.net.URI;
import java.time.Instant;
import java.util.List;

@RestControllerAdvice
public class GlobalExceptionHandler {
    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<ProblemDetail> resourceNotFound(ResourceNotFoundException e, HttpServletRequest request){

        ErrorType err = ErrorType.RESOURCE_NOT_FOUND;

        ProblemDetail problem = ProblemDetail.forStatus(err.getStatus());
        problem.setTitle(err.getTitle());
        problem.setType(URI.create(err.getUri()));
        problem.setDetail("Tarefa não encontrada");
        problem.setInstance(URI.create(request.getRequestURI()));


        return ResponseEntity
                .status(err.getStatus())
                .contentType(MediaType.APPLICATION_PROBLEM_JSON)
                .body(problem);
    }

    @ExceptionHandler(DatabaseException.class)
    public ResponseEntity<ProblemDetail> database(DatabaseException e, HttpServletRequest request){
        ErrorType err = ErrorType.INTEGRITY_VIOLATION;

        ProblemDetail problem = ProblemDetail.forStatus(err.getStatus());
        problem.setTitle(err.getTitle());
        problem.setType(URI.create(err.getUri()));
        problem.setDetail("Violação de Integridade");
        problem.setInstance(URI.create(request.getRequestURI()));

        return ResponseEntity
                .status(err.getStatus())
                .contentType(MediaType.APPLICATION_PROBLEM_JSON)
                .body(problem);
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ProblemDetail> methodArgumentNotValid(MethodArgumentNotValidException e, HttpServletRequest request){
        ErrorType err = ErrorType.INVALID_DATA;

        ProblemDetail problem = ProblemDetail.forStatus(err.getStatus());
        problem.setTitle(err.getTitle());
        problem.setType(URI.create(err.getUri()));
        problem.setDetail("Um ou mais campos estão inválidos");
        problem.setInstance(URI.create(request.getRequestURI()));

        List<FieldViolation> violations = e.getBindingResult()
                .getFieldErrors()
                .stream()
                .map(error ->
                        new FieldViolation(
                                error.getField(),
                                error.getDefaultMessage()))
                .toList();

        problem.setProperty("violations", violations);

        return ResponseEntity
                .badRequest()
                .contentType(MediaType.APPLICATION_PROBLEM_JSON)
                .body(problem);
    }


}
