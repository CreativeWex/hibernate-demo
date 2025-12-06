package com.bereznev.hibernate_demo.constants;

import lombok.experimental.UtilityClass;

@UtilityClass
public class GlobalExceptionHandlerMetrics {
  public static final String RQ_UID_HEADER_NAME = "X-Request-ID";
  public static final String ERROR_USER_NOT_FOUND = "user_not_found";
  public static final String ERROR_OPTIMISTIC_LOCK_CONFLICT = "optimistic_lock_conflict";
  public static final String ERROR_DUPLICATE_EMAIL = "duplicate_email";
  public static final String ERROR_VALIDATION = "validation_error";
  public static final String ERROR_CONSTRAINT_VIOLATION = "constraint_violation";
  public static final String ERROR_MALFORMED_JSON = "malformed_json";
  public static final String ERROR_INTERNAL = "internal_error";

  public static final String MSG_OPTIMISTIC_LOCK_CONFLICT = "Конфликт версий при обновлении пользователя";
  public static final String MSG_DUPLICATE_EMAIL = "Пользователь с таким email уже существует";
  public static final String MSG_MALFORMED_JSON = "Некорректный формат JSON в теле запроса";
  public static final String MSG_INTERNAL_ERROR = "Произошла непредвиденная ошибка сервера";
}
