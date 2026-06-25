package com.paypilot.backend.common.exception;

import com.paypilot.backend.common.constant.MessageConstants;
import com.paypilot.backend.auth.domain.exception.AuthAccountAlreadyExistsException;
import com.paypilot.backend.auth.domain.exception.InvalidAuthAccountException;
import com.paypilot.backend.auth.domain.exception.InvalidCredentialsException;
import com.paypilot.backend.user.domain.exception.InvalidUserException;
import com.paypilot.backend.user.domain.exception.UserNotFoundException;
import com.paypilot.backend.common.response.ErrorResponse;
import com.paypilot.backend.common.response.Response;
import java.time.Instant;
import java.time.LocalDateTime;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {
    private static final Logger log = LoggerFactory.getLogger(GlobalExceptionHandler.class);

    @ExceptionHandler(Exception.class)
    public ResponseEntity<Response<ErrorResponse>> handleException(Exception ex) {
        log.error(MessageConstants.UNHANDLED_APPLICATION_EXCEPTION, ex);
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body(new Response<>(
                        false,
                        MessageConstants.UNEXPECTED_ERROR,
                        MessageConstants.INTERNAL_SERVER_ERROR,
                        new ErrorResponse(MessageConstants.INTERNAL_SERVER_ERROR, Instant.now()),
                        LocalDateTime.now()
                ));
    }

    @ExceptionHandler(InvalidUserException.class)
    public ResponseEntity<Response<ErrorResponse>> handleInvalidUserException(InvalidUserException ex) {
        return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                .body(errorBody(MessageConstants.INVALID_REQUEST, ex.getMessage()));
    }

    @ExceptionHandler(InvalidAuthAccountException.class)
    public ResponseEntity<Response<ErrorResponse>> handleInvalidAuthAccountException(InvalidAuthAccountException ex) {
        return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                .body(errorBody(MessageConstants.INVALID_AUTH_REQUEST, ex.getMessage()));
    }

    @ExceptionHandler(AuthAccountAlreadyExistsException.class)
    public ResponseEntity<Response<ErrorResponse>> handleAuthAccountAlreadyExistsException(AuthAccountAlreadyExistsException ex) {
        return ResponseEntity.status(HttpStatus.CONFLICT)
                .body(errorBody(MessageConstants.AUTH_ACCOUNT_ALREADY_EXISTS_TITLE, ex.getMessage()));
    }

    @ExceptionHandler(InvalidCredentialsException.class)
    public ResponseEntity<Response<ErrorResponse>> handleInvalidCredentialsException(InvalidCredentialsException ex) {
        return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                .body(errorBody(MessageConstants.INVALID_CREDENTIALS, ex.getMessage()));
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Response<ErrorResponse>> handleMethodArgumentNotValidException(MethodArgumentNotValidException ex) {
        String validationMessage = ex.getBindingResult().getFieldErrors().stream()
                .findFirst()
                .map(fieldError -> fieldError.getDefaultMessage() == null
                        ? MessageConstants.INVALID_REQUEST
                        : fieldError.getDefaultMessage())
                .orElse(MessageConstants.INVALID_REQUEST);

        return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                .body(errorBody(MessageConstants.INVALID_REQUEST, validationMessage));
    }

    @ExceptionHandler(UserNotFoundException.class)
    public ResponseEntity<Response<ErrorResponse>> handleUserNotFoundException(UserNotFoundException ex) {
        return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body(errorBody(MessageConstants.USER_NOT_FOUND_TITLE, ex.getMessage()));
    }

    private Response<ErrorResponse> errorBody(String message, String error) {
        return new Response<>(
                false,
                message,
                error,
                new ErrorResponse(error, Instant.now()),
                LocalDateTime.now()
        );
    }
}
