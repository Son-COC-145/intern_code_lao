package com.lao.core.exception.domain;

import com.lao.core.constant.Constant.SpecialCharacter;
import com.lao.core.constant.I18nKey;
import com.lao.core.exception.core.DomainException;
import com.lao.core.restful.response.wrapper.FieldError;
import java.util.Collection;
import java.util.LinkedList;
import java.util.List;
import lombok.Getter;

/**
 * Dùng trong trường hợp kiểm tra điều kiện dữ liệu không chính xác hoặc không đúng nghiệp vụ.
 *
 * @author sfnvm
 */
@Getter
public class FieldValidationException extends DomainException {

  private static final String FIELD_VALIDATION_EXCEPTION = "Field validation exception";

  private final transient List<FieldError> fieldViolations;

  public FieldValidationException(final FieldError error) {
    super(FIELD_VALIDATION_EXCEPTION, error.getField(), error.getKey());
    this.fieldViolations = List.of(error);
  }

  public FieldValidationException(final Collection<FieldError> errors) {
    super(FIELD_VALIDATION_EXCEPTION, SpecialCharacter.BLANK, null);
    this.fieldViolations = new LinkedList<>(errors);
  }

  public FieldValidationException(
      final Collection<FieldError> errors,
      final I18nKey key,
      final Object... objects) {
    super(key, SpecialCharacter.BLANK, objects);
    this.fieldViolations = new LinkedList<>(errors);
  }
}
