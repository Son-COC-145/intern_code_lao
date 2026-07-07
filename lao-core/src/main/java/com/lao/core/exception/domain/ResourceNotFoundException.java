package com.lao.core.exception.domain;

import com.lao.core.constant.I18nKey;
import com.lao.core.enums.CommonErrorCode;
import com.lao.core.exception.core.DomainException;
import com.lao.core.restful.response.wrapper.FieldError;
import java.util.ArrayList;
import java.util.List;
import lombok.Getter;

/**
 * Dùng trong trường hợp không tìm thấy resource với các điều kiện đầu vào.
 *
 * @author sfnvm
 */
@Getter
public class ResourceNotFoundException extends DomainException {

  private static final String MSG = "Resource not found";

  private final transient List<FieldError> fieldViolations;

  public ResourceNotFoundException(List<FieldError> fieldViolations, final Object... objects) {
    super(MSG, null, CommonErrorCode.RESOURCE_ID_NOT_FOUND, objects);
    this.fieldViolations = fieldViolations;
  }

  public ResourceNotFoundException(
      final Object... objects
  ) {
    super(MSG, null, CommonErrorCode.RESOURCE_ID_NOT_FOUND, objects);
    this.fieldViolations = new ArrayList<>();
  }

  public ResourceNotFoundException(
      final I18nKey key,
      final Object... objects
  ) {
    super(MSG, null, key, objects);
    this.fieldViolations = new ArrayList<>();
  }

  public ResourceNotFoundException(
      final I18nKey key,
      final String field,
      final Object... objects
  ) {
    super(MSG, field, key, objects);
    this.fieldViolations = new ArrayList<>();
  }
}
