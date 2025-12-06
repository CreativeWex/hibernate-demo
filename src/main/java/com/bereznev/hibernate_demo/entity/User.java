package com.bereznev.hibernate_demo.entity;

import jakarta.persistence.*;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Min;
import lombok.*;
import org.hibernate.annotations.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "users")
@SequenceGenerator(
    name = "user_seq",
    sequenceName = "user_seq",
    allocationSize = 50,
    initialValue = 1
)
@NoArgsConstructor
@Getter
@Setter
public class User {
  @Id
  @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "user_seq")
  private Long id;

  @Column(nullable = false, unique = true, name = "email")
  @Email
  private String email;

  @Column(nullable = false, name = "name")
  @Min(value = 2, message = "Недопустимое количество символов в имени")
  private String name;

  @Column(nullable = false, name = "status")
  private String status;

  @Column(name = "created_at")
  @CreationTimestamp
  private LocalDateTime createdAt;

  public User(String email, String name, String status) {
    this.email = email;
    this.name = name;
    this.status = status;
  }
}
