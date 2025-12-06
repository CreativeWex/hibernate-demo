package com.bereznev.hibernate_demo.api;

import com.bereznev.hibernate_demo.dto.UserResponse;
import com.bereznev.hibernate_demo.entity.User;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.ExampleObject;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;

@Tag(
    name = "Пользователи API",
    description = "Операции CRUD для управления пользователями с отслеживанием корреляционного ID"
)
@Validated
public interface UserApi {

  @Operation(
      summary = "Получить всех пользователей",
      description = "Возвращает список всех пользователей системы"
  )
  @ApiResponses({
      @ApiResponse(
          responseCode = "200",
          description = "Пользователи успешно получены",
          content = @Content(
              mediaType = "application/json",
              schema = @Schema(implementation = UserResponse.class),
              examples = @ExampleObject(
                  name = "Успешный ответ getAll",
                  summary = "Список пользователей",
                  description = "Пример успешного ответа при получении всех пользователей",
                  value = """
                        {
                          "message": "success",
                          "content": [
                            {
                              "id": 1,
                              "email": "user1@example.com",
                              "name": "Иван Иванов",
                              "status": "ACTIVE",
                              "createdAt": "2025-12-07T10:00:00",
                              "version": 1
                            },
                            {
                              "id": 2,
                              "email": "user2@example.com",
                              "name": "Пётр Петров",
                              "status": "BLOCKED",
                              "createdAt": "2025-12-07T10:05:00",
                              "version": 3
                            }
                          ]
                        }
                        """
              )
          )
      ),
      @ApiResponse(
          responseCode = "500",
          description = "Внутренняя ошибка сервера",
          content = @Content(
              mediaType = "application/json",
              examples = @ExampleObject(
                  name = "Ошибка сервера",
                  value = """
                        {
                          "message": "internal_error",
                          "content": "Unexpected server error"
                        }
                        """
              )
          )
      )
  })
  @GetMapping
  ResponseEntity<UserResponse> getAll();

  @Operation(
      summary = "Получить пользователя по ID",
      description = "Возвращает данные одного пользователя по уникальному идентификатору"
  )
  @ApiResponses({
      @ApiResponse(
          responseCode = "200",
          description = "Пользователь найден",
          content = @Content(
              mediaType = "application/json",
              schema = @Schema(implementation = UserResponse.class),
              examples = @ExampleObject(
                  name = "Успешный ответ getById",
                  summary = "Один пользователь",
                  description = "Пример успешного ответа при получении пользователя по ID",
                  value = """
                        {
                          "message": "success",
                          "content": {
                            "id": 1,
                            "email": "user1@example.com",
                            "name": "Иван Иванов",
                            "status": "ACTIVE",
                            "createdAt": "2025-12-07T10:00:00",
                            "version": 1
                          }
                        }
                        """
              )
          )
      ),
      @ApiResponse(
          responseCode = "404",
          description = "Пользователь не найден",
          content = @Content(
              mediaType = "application/json",
              examples = @ExampleObject(
                  name = "Пользователь не найден",
                  value = """
                        {
                          "message": "user_not_found",
                          "content": "Пользователь с id=999 не найден"
                        }
                        """
              )
          )
      ),
      @ApiResponse(
          responseCode = "500",
          description = "Внутренняя ошибка сервера",
          content = @Content(
              mediaType = "application/json",
              examples = @ExampleObject(
                  name = "Ошибка сервера",
                  value = """
                        {
                          "message": "internal_error",
                          "content": "Unexpected server error"
                        }
                        """
              )
          )
      )
  })
  @GetMapping("/{id}")
  ResponseEntity<UserResponse> getById(
      @Parameter(description = "Уникальный идентификатор пользователя", required = true, example = "1")
      @PathVariable Long id
  );

  @Operation(
      summary = "Удалить пользователя по ID",
      description = "Полностью удаляет пользователя и связанные данные (каскадное удаление)"
  )
  @ApiResponses({
      @ApiResponse(
          responseCode = "200",
          description = "Пользователь успешно удален",
          content = @Content(
              mediaType = "application/json",
              schema = @Schema(implementation = UserResponse.class),
              examples = @ExampleObject(
                  name = "Успешный ответ deleteById",
                  summary = "Успешное удаление",
                  description = "Пример успешного ответа при удалении пользователя",
                  value = """
                        {
                          "message": "success",
                          "content": ""
                        }
                        """
              )
          )
      ),
      @ApiResponse(
          responseCode = "404",
          description = "Пользователь не найден",
          content = @Content(
              mediaType = "application/json",
              examples = @ExampleObject(
                  name = "Пользователь не найден",
                  value = """
                        {
                          "message": "user_not_found",
                          "content": "Пользователь с id=999 не найден"
                        }
                        """
              )
          )
      ),
      @ApiResponse(
          responseCode = "500",
          description = "Внутренняя ошибка сервера",
          content = @Content(
              mediaType = "application/json",
              examples = @ExampleObject(
                  name = "Ошибка сервера",
                  value = """
                        {
                          "message": "internal_error",
                          "content": "Unexpected server error"
                        }
                        """
              )
          )
      )
  })
  @DeleteMapping("/{id}/delete")
  ResponseEntity<UserResponse> deleteById(
      @Parameter(description = "Идентификатор пользователя для удаления", required = true, example = "1")
      @PathVariable Long id
  );

  @Operation(
      summary = "Создать нового пользователя",
      description = "Регистрирует нового пользователя с автоматической генерацией ID через sequence"
  )
  @ApiResponses({
      @ApiResponse(
          responseCode = "200",
          description = "Пользователь успешно создан",
          content = @Content(
              mediaType = "application/json",
              schema = @Schema(implementation = UserResponse.class),
              examples = @ExampleObject(
                  name = "Успешный ответ save",
                  summary = "Успешное создание",
                  description = "Пример успешного ответа при создании пользователя",
                  value = """
                        {
                          "message": "success",
                          "content": ""
                        }
                        """
              )
          ),
          headers = {
              @io.swagger.v3.oas.annotations.headers.Header(
                  name = "X-Request-ID",
                  description = "Корреляционный идентификатор запроса",
                  schema = @Schema(type = "string", example = "123e4567-e89b-12d3-a456-426614174000")
              )
          }
      ),
      @ApiResponse(
          responseCode = "400",
          description = "Некорректные данные (формат email, длина имени)",
          content = @Content(
              mediaType = "application/json",
              examples = @ExampleObject(
                  name = "Некорректные данные",
                  value = """
                        {
                          "message": "validation_error",
                          "content": "Некорректный email или имя пользователя"
                        }
                        """
              )
          )
      ),
      @ApiResponse(
          responseCode = "409",
          description = "Пользователь с таким email уже существует",
          content = @Content(
              mediaType = "application/json",
              examples = @ExampleObject(
                  name = "Конфликт email",
                  value = """
                        {
                          "message": "duplicate_email",
                          "content": "Пользователь с email user1@example.com уже существует"
                        }
                        """
              )
          )
      ),
      @ApiResponse(
          responseCode = "500",
          description = "Внутренняя ошибка сервера",
          content = @Content(
              mediaType = "application/json",
              examples = @ExampleObject(
                  name = "Ошибка сервера",
                  value = """
                        {
                          "message": "internal_error",
                          "content": "Unexpected server error"
                        }
                        """
              )
          )
      )
  })
  @PostMapping("/add")
  ResponseEntity<UserResponse> save(
      @Parameter(
          description = "Данные пользователя для создания",
          examples = {
              @ExampleObject(
                  name = "Пример тела запроса createUser",
                  summary = "Пример User JSON",
                  value = """
                        {
                          "email": "new.user@example.com",
                          "name": "Новый Пользователь",
                          "status": "ACTIVE"
                        }
                        """
              )
          }
      )
      @Valid @RequestBody User user
  );

  @Operation(
      summary = "Обновить существующего пользователя",
      description = "Обновляет данные пользователя с поддержкой optimistic locking (@Version)"
  )
  @ApiResponses({
      @ApiResponse(
          responseCode = "200",
          description = "Пользователь успешно обновлен",
          content = @Content(
              mediaType = "application/json",
              schema = @Schema(implementation = UserResponse.class),
              examples = @ExampleObject(
                  name = "Успешный ответ update",
                  summary = "Успешное обновление",
                  description = "Пример успешного ответа при обновлении пользователя",
                  value = """
                        {
                          "message": "success",
                          "content": ""
                        }
                        """
              )
          ),
          headers = {
              @io.swagger.v3.oas.annotations.headers.Header(
                  name = "X-Request-ID",
                  description = "Корреляционный идентификатор запроса",
                  schema = @Schema(type = "string", example = "123e4567-e89b-12d3-a456-426614174000")
              )
          }
      ),
      @ApiResponse(
          responseCode = "400",
          description = "Некорректные данные обновления",
          content = @Content(
              mediaType = "application/json",
              examples = @ExampleObject(
                  name = "Ошибка валидации",
                  value = """
                        {
                          "message": "validation_error",
                          "content": "Некорректное имя или email пользователя"
                        }
                        """
              )
          )
      ),
      @ApiResponse(
          responseCode = "404",
          description = "Пользователь для обновления не найден",
          content = @Content(
              mediaType = "application/json",
              examples = @ExampleObject(
                  name = "Пользователь не найден",
                  value = """
                        {
                          "message": "user_not_found",
                          "content": "Пользователь с id=999 не найден"
                        }
                        """
              )
          )
      ),
      @ApiResponse(
          responseCode = "409",
          description = "Конфликт optimistic locking (несовпадение версии)",
          content = @Content(
              mediaType = "application/json",
              examples = @ExampleObject(
                  name = "Конфликт версий",
                  value = """
                        {
                          "message": "optimistic_lock_conflict",
                          "content": "Конфликт версий при обновлении пользователя"
                        }
                        """
              )
          )
      ),
      @ApiResponse(
          responseCode = "500",
          description = "Внутренняя ошибка сервера",
          content = @Content(
              mediaType = "application/json",
              examples = @ExampleObject(
                  name = "Ошибка сервера",
                  value = """
                        {
                          "message": "internal_error",
                          "content": "Unexpected server error"
                        }
                        """
              )
          )
      )
  })
  @PutMapping("/{id}/update")
  ResponseEntity<UserResponse> update(
      @Parameter(description = "ID пользователя для обновления", required = true, example = "1")
      @PathVariable("id") Long oldUserId,

      @Parameter(
          description = "Обновленные данные пользователя",
          examples = {
              @ExampleObject(
                  name = "Пример тела запроса updateUser",
                  summary = "Пример User JSON для обновления",
                  value = """
                        {
                          "email": "updated.user@example.com",
                          "name": "Обновлённое Имя",
                          "status": "BLOCKED"
                        }
                        """
              )
          }
      )
      @Valid @RequestBody User newUser
  );
}