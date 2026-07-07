package com.lao.core.config.security;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import java.util.List;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/**
 * Extract những thông tin lấy được từ trong JWT token, các trường sẽ tùy thuộc vào cấu trúc phía
 * Auth Service đã define.
 *
 * @author sfnvm
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class JwtUser {

  private Long exp;
  private Long iat;

  private List<String> authorities;

  private JwtUserContext context;
}
