package com.bereznev.hibernate_demo.exception;

import com.bereznev.hibernate_demo.dto.UserResponse;
import jakarta.persistence.OptimisticLockException;
import lombok.extern.slf4j.Slf4j;
import org.springframework.dao.DuplicateKeyException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.validation.BindException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import jakarta.validation.ConstraintViolation;
import jakarta.validation.ConstraintViolationException;
import java.util.List;

import static com.bereznev.hibernate_demo.constants.GlobalExceptionHandlerMetrics.*;

@Slf4j
@RestControllerAdvice
public class GlobalExceptionHandler {

  @ExceptionHandler(NoSuchUserException.class)
  public ResponseEntity<UserResponse> handleNoSuchUser(NoSuchUserException ex) {
    log.error("Пользователь не найден: {}", ex.getMessage());
    return errorResponse(ERROR_USER_NOT_FOUND, ex.getMessage());
  }

  @ExceptionHandler(OptimisticLockException.class)
  public ResponseEntity<UserResponse> handleOptimisticLock(OptimisticLockException ex) {
    log.error("Optimistic locking конфликт: {}", ex.getMessage());
    return errorResponse(ERROR_OPTIMISTIC_LOCK_CONFLICT, MSG_OPTIMISTIC_LOCK_CONFLICT);
  }

  @ExceptionHandler(DuplicateKeyException.class)
  public ResponseEntity<UserResponse> handleDuplicateKey(DuplicateKeyException ex) {
    log.error("Дубликат email: {}", ex.getMessage());
    return errorResponse(ERROR_DUPLICATE_EMAIL, MSG_DUPLICATE_EMAIL);
  }

  @ExceptionHandler(MethodArgumentNotValidException.class)
  public ResponseEntity<UserResponse> handleValidation(MethodArgumentNotValidException ex) {
    log.error("Ошибка валидации @RequestBody: {}", ex.getMessage());
    List<String> errors = ex.getBindingResult().getFieldErrors().stream()
        .map(err -> err.getField() + ": " + err.getDefaultMessage())
        .toList();
    return errorResponse(ERROR_VALIDATION, errors);
  }

  @ExceptionHandler(BindException.class)
  public ResponseEntity<UserResponse> handleBindException(BindException ex) {
    log.error("Ошибка валидации параметров: {}", ex.getMessage());
    List<String> errors = ex.getBindingResult().getFieldErrors().stream()
        .map(err -> err.getField() + ": " + err.getDefaultMessage())
        .toList();
    return errorResponse(ERROR_VALIDATION, errors);
  }

  @ExceptionHandler(ConstraintViolationException.class)
  public ResponseEntity<UserResponse> handleConstraintViolation(ConstraintViolationException ex) {
    log.error("ConstraintViolation: {}", ex.getMessage());
    List<String> errors = ex.getConstraintViolations().stream()
        .map(ConstraintViolation::getMessage)
        .toList();
    return errorResponse(ERROR_CONSTRAINT_VIOLATION, errors);
  }

  @ExceptionHandler(HttpMessageNotReadableException.class)
  public ResponseEntity<UserResponse> handleMalformedJson(HttpMessageNotReadableException ex) {
    log.error("Некорректный JSON: {}", ex.getMessage());
    return errorResponse(ERROR_MALFORMED_JSON, MSG_MALFORMED_JSON);
  }

  @ExceptionHandler(Exception.class)
  public ResponseEntity<UserResponse> handleGenericException(Exception ex) {
    log.error("Неожиданная ошибка: ", ex);
    return errorResponse(ERROR_INTERNAL, MSG_INTERNAL_ERROR);
  }

  private ResponseEntity<UserResponse> errorResponse(String message, Object content) {
    UserResponse response = UserResponse.builder()
        .message(message)
        .content(content)
        .build();
    return ResponseEntity.status(HttpStatus.BAD_REQUEST)
        .header(RQ_UID_HEADER_NAME, getCurrentRqUid())
        .body(response);
  }

  private String getCurrentRqUid() {
    return org.slf4j.MDC.get("rqUid") != null ?
        org.slf4j.MDC.get("rqUid") :
        java.util.UUID.randomUUID().toString();
  }
}