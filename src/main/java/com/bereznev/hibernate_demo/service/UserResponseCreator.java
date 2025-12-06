package com.bereznev.hibernate_demo.service;

import com.bereznev.hibernate_demo.dao.UserDao;
import com.bereznev.hibernate_demo.dto.UserResponse;
import com.bereznev.hibernate_demo.entity.User;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import static com.bereznev.hibernate_demo.constants.GlobalExceptionHandlerMetrics.RQ_UID_HEADER_NAME;

@Service
@RequiredArgsConstructor
@Slf4j
public class UserResponseCreator {
  private static final String SUCCESS_OPERATION_MESSAGE = "success";
  private static final String EMPTY_OPERATION_MESSAGE = "";
  private final UserDao userDao;

  public ResponseEntity<UserResponse> getAll(String rqUid) {
    return successResponse(userDao.getAll(rqUid), rqUid);
  }

  public ResponseEntity<UserResponse> getById(Long id, String rqUid) {
    return successResponse(userDao.getById(id, rqUid), rqUid);
  }

  public ResponseEntity<UserResponse> deleteById(Long id, String rqUid) {
    userDao.deleteById(id, rqUid);
    return successResponse(null, rqUid);
  }

  public ResponseEntity<UserResponse> save(@Valid User user, String rqUid) {
    userDao.save(user, rqUid);
    return successResponse(null, rqUid);
  }

  public ResponseEntity<UserResponse> update(Long oldUserId, @Valid User newUser, String rqUid) {
    userDao.update(oldUserId, newUser, rqUid);
    return successResponse(null, rqUid);
  }

  private <T> ResponseEntity<UserResponse> successResponse(T content, String rqUid) {
    UserResponse response = UserResponse.builder()
        .message(SUCCESS_OPERATION_MESSAGE)
        .content(content != null ? content : EMPTY_OPERATION_MESSAGE)
        .build();
    return ResponseEntity.ok()
        .header(RQ_UID_HEADER_NAME, rqUid)
        .body(response);
  }
}
