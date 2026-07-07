package com.lao.core.filter;

import com.lao.core.config.security.AppUserDetails;
import com.lao.core.config.security.JwtTokenProvider;
import com.lao.core.config.security.JwtUser;
import com.lao.core.util.CollectionUtils;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.lang.NonNull;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

/**
 * Jwt authentication filter
 *
 * @author TrungPT33
 */
@Slf4j
@Component
@ConditionalOnProperty(
    matchIfMissing = true,
    name = "vas.enable.core.jwt.filter",
    havingValue = "true"
)
@RequiredArgsConstructor
public class JwtAuthenticationFilter extends OncePerRequestFilter {

  private final JwtTokenProvider jwtTokenProvider;

  // TODO: Check redis for blacklist token.

  @Override
  protected void doFilterInternal(
      @NonNull HttpServletRequest request,
      @NonNull HttpServletResponse response,
      @NonNull FilterChain filterChain
  ) throws ServletException, IOException {
    try {
      //get token from header
      String jwt = jwtTokenProvider.resolveToken(request);
      if (!StringUtils.isBlank(jwt) && jwtTokenProvider.validateToken(jwt)) {
        JwtUser jwtUser = jwtTokenProvider.getUserInfoFromToken(jwt);

        // Granted Authorities.
        List<GrantedAuthority> authorities = new ArrayList<>();
        if (CollectionUtils.isNotEmpty(jwtUser.getAuthorities())) {
          authorities = jwtTokenProvider.getAuthorities(jwtUser.getAuthorities());
        }

        // User Principal.
        AppUserDetails userPrincipal = new AppUserDetails(
            // AesUtils.decrypt(aesKey, aesIv, jwtUser.getContext().getMsisdn()),
            String.valueOf(jwtUser.getContext().getUserId()),
            "",
            authorities
        );

        userPrincipal.setJwtToken(jwt);
        userPrincipal.setExp(jwtUser.getExp());
        userPrincipal.setIat(jwtUser.getIat());
        userPrincipal.setContext(jwtUser.getContext());

        UsernamePasswordAuthenticationToken authentication =
            new UsernamePasswordAuthenticationToken(
                userPrincipal,
                null,
                authorities
            );
        authentication.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));
        SecurityContextHolder.getContext().setAuthentication(authentication);
      }
    } catch (Exception ex) {
      log.error("Could not set user authentication in security context", ex);
    }
    filterChain.doFilter(request, response);
  }
}

