package com.bereznev.hibernate_demo.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.*;

@AllArgsConstructor
@Builder
@Setter
@Getter
public class UserResponse {
  @JsonProperty("message")
  private final String message;

  @JsonProperty("content")
  private final Object content;
}
