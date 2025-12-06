package com.bereznev.hibernate_demo.exception;

public class NoSuchUserException extends RuntimeException {
  private static final String NO_SUCH_USER_MESSAGE = "rqUid = %s. Отсутствует пользователь с id=%s";

  public NoSuchUserException(Long id, String rqUid) {
    super(NO_SUCH_USER_MESSAGE.formatted(rqUid, id));
  }
}
