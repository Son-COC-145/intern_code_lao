package com.lao.core.dto;

import java.nio.ByteBuffer;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.experimental.FieldNameConstants;

@Getter
@Builder
@FieldNameConstants
@NoArgsConstructor
@AllArgsConstructor
public class FileDetail {

  private String name;
  private String extension;
  private String fullName;
  private long size;
  private ByteBuffer content;
}
