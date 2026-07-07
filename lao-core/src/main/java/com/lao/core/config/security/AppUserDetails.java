package com.lao.core.config.security;

import java.util.Collection;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.User;

@Getter
@Setter
@EqualsAndHashCode(callSuper = true)
public class AppUserDetails extends User {

  private String refreshToken;
  private String jwtToken;

  private Long exp;
  private Long iat;

  private JwtUserContext context;

  public AppUserDetails(
      String username,
      String password,
      Collection<? extends GrantedAuthority> authorities
  ) {
    super(username, password, authorities);
  }

  public AppUserDetails(
      String username,
      String password,
      Collection<? extends GrantedAuthority> authorities,
      String jwtToken,
      String refreshToken,
      Long exp,
      Long iat,
      JwtUserContext context
  ) {
    super(username, password, authorities);
    this.jwtToken = jwtToken;
    this.refreshToken = refreshToken;
    this.exp = exp;
    this.iat = iat;
    this.context = context;
  }
}
