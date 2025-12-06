package com.bereznev.hibernate_demo.controller;

import com.bereznev.hibernate_demo.api.UserApi;
import com.bereznev.hibernate_demo.dto.UserResponse;
import com.bereznev.hibernate_demo.entity.User;
import com.bereznev.hibernate_demo.service.UserResponseCreator;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping(value = "/api/v1/users")
@RequiredArgsConstructor
@Slf4j
public class UserController implements UserApi {
  private final UserResponseCreator userResponseCreator;

  @GetMapping
  @Override
  public ResponseEntity<UserResponse> getAll() {
    String rqUid = UUID.randomUUID().toString();
    log.info("rqUid = {}. Входящий запрос getAll", rqUid);
    return userResponseCreator.getAll(rqUid);
  }

  @GetMapping("/{id}")
  @Override
  public ResponseEntity<UserResponse> getById(@PathVariable Long id) {
    String rqUid = UUID.randomUUID().toString();
    log.info("rqUid = {}. Входящий запрос getById({})", rqUid, id);
    return userResponseCreator.getById(id, rqUid);
  }

  @DeleteMapping("/{id}/delete")
  @Override
  public ResponseEntity<UserResponse> deleteById(@PathVariable Long id) {
    String rqUid = UUID.randomUUID().toString();
    log.info("rqUid = {}. Входящий запрос deleteById({})", rqUid, id);
    return userResponseCreator.deleteById(id, rqUid);
  }

  @PostMapping("/add")
  @Override
  public ResponseEntity<UserResponse> save(@RequestBody @Valid User user) {
    String rqUid = UUID.randomUUID().toString();
    log.info("rqUid = {}. Входящий запрос save(...)", rqUid);
    return userResponseCreator.save(user, rqUid);
  }

  @PutMapping("/{id}/update")
  @Override
  public ResponseEntity<UserResponse> update(@PathVariable Long oldUserId, @RequestBody @Valid User newUser) {
    String rqUid = UUID.randomUUID().toString();
    log.info("rqUid = {}. Входящий запрос save({}, ...)", rqUid, oldUserId);
    return userResponseCreator.update(oldUserId, newUser, rqUid);
  }
}
