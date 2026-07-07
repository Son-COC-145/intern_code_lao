package com.lao.core.restful.response.wrapper;

import java.util.ArrayList;
import java.util.List;

import com.lao.core.enums.StatusCode;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.Accessors;
import lombok.val;

/**
 * @author trungpt
 */
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Accessors(chain = true)
public class BaseResponse<T> {
  private int code;
  private String message;
  private T data;

  @Builder.Default
  private Metadata metadata = new Metadata();

  public void setStatusCode(StatusCode statusCode) {
    this.code = statusCode.getValue();
    this.message = statusCode.getMessage();
  }

  public static <E> BaseResponse<E> of(final Result<E> result) {
    val response = new BaseResponse<E>();
    response.setStatusCode(StatusCode.SUCCESS);
    response.data = result.getData();
    return response;
  }

  public static <T> BaseResponse<T> of(T result) {
    val response = new BaseResponse<T>();
    response.setStatusCode(StatusCode.SUCCESS);
    response.data = result;
    return response;
  }

  public static <E> BaseResponse<List<E>> ofPage(final PageData<E> page) {
    val response = new BaseResponse<List<E>>();
    response.setStatusCode(StatusCode.SUCCESS);
    response.data = page.getContent();

    response.metadata.setPage(page.getNumber());
    response.metadata.setTotalPage(page.getTotalPages());
    response.metadata.setHasNextPage(page.getHasNext());
    response.metadata.setHasPreviousPage(page.getHasPrevious());
    response.metadata.setSize(page.getSize());
    response.metadata.setTotalElements(page.getTotalElements());

    return response;
  }

  public static BaseResponse<Void> success(String message) {
    val response = new BaseResponse<Void>();
    response.setStatusCode(StatusCode.SUCCESS);
    return response;
  }

  public static BaseResponse<Void> fail(final String message) {
    return fail(message, (String) null);
  }

  public static BaseResponse<Void> fail(final List<FieldViolation> errors) {
    return fail(null, errors);
  }

  public static BaseResponse<Void> fail(final String message, final List<FieldViolation> errors) {
    val response = new BaseResponse<Void>();
    response.setStatusCode(StatusCode.FAILURE);
    response.metadata.setMessage(message);
    response.metadata.setErrors((errors != null) ? new ArrayList<>(errors) : null);
    return response;
  }

  public static BaseResponse<Void> fail(final String message, final String field) {
    return fail(message, field, null);
  }

  public static BaseResponse<Void> fail(
      final String message,
      final String field,
      final List<FieldViolation> errors) {
    val response = new BaseResponse<Void>();
    response.setStatusCode(StatusCode.FAILURE);
    response.metadata.setMessage(message);
    response.metadata.setField(field);
    response.metadata.setErrors((errors != null) ? new ArrayList<>(errors) : null);
    return response;
  }
  public static BaseResponse<Void> fail(
          final String message,
          final int code) {
    val response = new BaseResponse<Void>();
    response.setCode(code);
    response.metadata.setMessage(message);
    return response;
  }

  public static BaseResponse<Void> fail(String message, int code, Object fields) {
    val response = new BaseResponse<Void>();
    response.setCode(code);
    response.metadata.setMessage(message);
    if (fields != null) {
      response.metadata.setExtraData(fields);
    }
    return response;
  }
}
