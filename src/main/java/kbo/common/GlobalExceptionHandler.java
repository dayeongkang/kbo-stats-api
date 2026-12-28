package kbo.common;



import org.springframework.http.ResponseEntity;

import org.springframework.http.converter.HttpMessageNotReadableException;

import org.springframework.web.bind.MethodArgumentNotValidException;

import org.springframework.web.bind.MissingServletRequestParameterException;

import org.springframework.web.bind.annotation.ExceptionHandler;

import org.springframework.web.bind.annotation.RestControllerAdvice;

import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;

import org.springframework.web.server.ResponseStatusException;



import java.util.stream.Collectors;



@RestControllerAdvice

public class GlobalExceptionHandler {



    @ExceptionHandler(ResponseStatusException.class)

    public ResponseEntity<ErrorResponse> handleResponseStatus(ResponseStatusException e) {

        return ResponseEntity.status(e.getStatusCode())

                .body(new ErrorResponse(e.getStatusCode().value(), e.getReason()));

    }



    @ExceptionHandler(MissingServletRequestParameterException.class)

    public ResponseEntity<ErrorResponse> handleMissingParam(MissingServletRequestParameterException e) {

        return ResponseEntity.badRequest()

                .body(new ErrorResponse(400, e.getParameterName() + " 값이 필요합니다."));

    }



    @ExceptionHandler(MethodArgumentTypeMismatchException.class)

    public ResponseEntity<ErrorResponse> handleTypeMismatch(MethodArgumentTypeMismatchException e) {

        return ResponseEntity.badRequest()

                .body(new ErrorResponse(400, e.getName() + " 값의 형식이 올바르지 않습니다."));

    }



    @ExceptionHandler(MethodArgumentNotValidException.class)

    public ResponseEntity<ErrorResponse> handleValidation(MethodArgumentNotValidException e) {

        String message = e.getBindingResult().getFieldErrors().stream()

                .map(error -> error.getField() + ": " + error.getDefaultMessage())

                .collect(Collectors.joining(", "));



        return ResponseEntity.badRequest().body(new ErrorResponse(400, message));

    }



    @ExceptionHandler(HttpMessageNotReadableException.class)

    public ResponseEntity<ErrorResponse> handleNotReadable(HttpMessageNotReadableException e) {

        return ResponseEntity.badRequest()

                .body(new ErrorResponse(400, "요청 본문의 형식이 올바르지 않습니다."));

    }

}

