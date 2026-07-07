package com.lao.core.config.audit;

import com.lao.core.config.security.AppUserDetails;
import com.lao.core.exception.domain.PermissionDeniedException;
import com.lao.core.util.StringUtils;
import java.util.Objects;
import java.util.Optional;
import lombok.experimental.UtilityClass;
import lombok.extern.slf4j.Slf4j;
import lombok.val;
import org.springframework.security.core.context.SecurityContextHolder;

@Slf4j
@UtilityClass
public class AuditUtil {

  public String getCurrentAuditor() {
    try {
      return getCurrentUser().getContext().getUserId();
    } catch (Exception ex) {
      log.debug(ex.getMessage());
      throw new PermissionDeniedException();
    }
  }

  public Optional<String> findCurrentAuditor() {
    try {
      val currentUser = getCurrentUser();
      if (Objects.isNull(currentUser) || Objects.isNull(currentUser.getContext())) {
        return Optional.empty();
      }
      return Optional.ofNullable(currentUser.getContext().getUserId());
    } catch (Exception ex) {
      log.debug(ex.getMessage());
      return Optional.empty();
    }
  }

  public String getCurrentJwt() {
    try {
      return getCurrentUser().getJwtToken();
    } catch (Exception ex) {
      log.debug(ex.getMessage());
      throw new PermissionDeniedException();
    }
  }

  public Optional<String> findCurrentJwt() {
    try {
      val currentUser = getCurrentUser();
      if (Objects.isNull(currentUser) || Objects.isNull(currentUser.getContext())) {
        return Optional.empty();
      }
      return Optional.ofNullable(currentUser.getJwtToken());
    } catch (Exception ex) {
      log.debug(ex.getMessage());
      return Optional.empty();
    }
  }

  public String getCurrentBearerJwt() {
    val currentJwt = getCurrentJwt();
    if (currentJwt == null) {
      return null;
    }
    return String.format("%s %s", "Bearer", currentJwt);
  }

  public Optional<String> findCurrentBearerJwt() {
    try {
      val currentUser = getCurrentUser();
      if (Objects.isNull(currentUser)
          || Objects.isNull(currentUser.getContext())
          || StringUtils.isBlank(currentUser.getJwtToken())
      ) {
        return Optional.empty();
      }
      return Optional.of(String.format("%s %s", "Bearer", currentUser.getJwtToken()));
    } catch (Exception ex) {
      return Optional.empty();
    }
  }

  public AppUserDetails getCurrentUser() {
    return (AppUserDetails) SecurityContextHolder
        .getContext()
        .getAuthentication()
        .getPrincipal();
  }

  public Boolean isAnonymous() {
    return findCurrentAuditor().isEmpty();
  };
}
