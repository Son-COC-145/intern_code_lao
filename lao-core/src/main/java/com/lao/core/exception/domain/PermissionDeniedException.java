package com.lao.core.exception.domain;

import com.lao.core.constant.Constant.SpecialCharacter;
import com.lao.core.constant.I18nKey;
import com.lao.core.enums.CommonErrorCode;
import com.lao.core.exception.core.DomainException;
import com.lao.core.restful.response.wrapper.FieldError;
import java.util.ArrayList;
import java.util.List;
import lombok.Getter;

/**
 * Dùng trong trường hợp người dùng vi phạm phân quyền.
 *
 * @author sfnvm
 */
@Getter
public class PermissionDeniedException extends DomainException {

  private final transient List<FieldError> fieldViolations;

  public PermissionDeniedException(List<FieldError> fieldViolations) {
    super(CommonErrorCode.INVALID_PERMISSION);
    this.fieldViolations = fieldViolations;
  }

  public PermissionDeniedException() {
    super(CommonErrorCode.INVALID_PERMISSION);
    this.fieldViolations = new ArrayList<>();
  }

  public PermissionDeniedException(final I18nKey key, final Object... objects) {
    super("Permission Denied", SpecialCharacter.BLANK, key, objects);
    this.fieldViolations = new ArrayList<>();
  }
}
