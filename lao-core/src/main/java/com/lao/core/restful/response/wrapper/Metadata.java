package com.lao.core.restful.response.wrapper;

import java.util.List;
import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@Builder
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@AllArgsConstructor(access = AccessLevel.PROTECTED)
public class Metadata {

  private Integer page;
  private Integer size;
  private Integer totalPage;
  private Boolean hasNextPage;
  private Boolean hasPreviousPage;
  private Long totalElements;

  private List<FieldViolation> errors;
  private String message;
  private String field;
  private Object extraData;
}
