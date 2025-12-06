package com.bereznev.hibernate_demo.dao;

import com.bereznev.hibernate_demo.exception.NoSuchUserException;
import com.bereznev.hibernate_demo.entity.User;
import com.bereznev.hibernate_demo.repository.UserRepository;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Slf4j
public class UserDao {
  private final UserRepository userRepository;

  @Transactional(readOnly = true)
  public List<User> getAll(String rqUid) {
    List<User> users = userRepository.findAll();
    log.debug("rqUid = {}. Найдено {} пользователей", rqUid, users.size());
    return users;
  }

  @Transactional(readOnly = true)
  public User getById(Long id, String rqUid) {
    Optional<User> user = userRepository.findById(id);
    if (user.isEmpty()) {
      log.error("rqUid = {}. Отсутствует пользователь с id = {}", rqUid, id);
      throw new NoSuchUserException(id, rqUid);
    }
    log.debug("rqUid = {}. Найден пользователь с id = {}", rqUid, id);
    return user.get();
  }

  @Transactional
  public void deleteById(Long id, String rqUid) {
    User user = getById(id, rqUid);
    userRepository.delete(user);
    log.debug("rqUid = {}. Удален пользователь с id = {}", rqUid, id);
  }

  @Transactional
  public void save(@Valid User user, String rqUid) {
    if (user == null) {
      log.warn("rqUid = {}. Передан null-пользователь, сохранение будет пропущено", rqUid);
      return;
    }
    Long id = user.getId();
    if (userRepository.existsById(id)) {
      log.warn("rqUid = {}. Пользователь с id = {} уже существует, сохранение будет пропущено", rqUid, id);
      return;
    }
    userRepository.save(user);
    log.debug("rqUid = {}. Сохранен пользователь с id = {}", rqUid, id);
  }

  @Transactional
  public void update(Long oldUserId, @Valid User newUser, String rqUid) {
    if (newUser == null) {
      log.warn("rqUid = {}. Передан null-пользователь, обновление будет пропущено", rqUid);
      return;
    }
    User oldUser = getById(oldUserId, rqUid);
    oldUser.setName(newUser.getName());
    oldUser.setStatus(newUser.getStatus());
    oldUser.setEmail(newUser.getEmail());
    userRepository.save(oldUser);
    log.debug("rqUid = {}. Обновлен пользователь с id = {}", rqUid, oldUserId);
  }
}
