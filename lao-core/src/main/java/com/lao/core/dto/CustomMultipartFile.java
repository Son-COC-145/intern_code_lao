package com.lao.core.dto;

import feign.form.ContentType;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import lombok.AllArgsConstructor;
import org.springframework.lang.NonNull;
import org.springframework.web.multipart.MultipartFile;

@AllArgsConstructor
public class CustomMultipartFile implements MultipartFile {

  private byte[] input;
  private String fileName;
  private String originalFilename;

  @NonNull
  @Override
  public String getName() {
    return fileName;
  }

  @Override
  public String getOriginalFilename() {
    return originalFilename;
  }

  @Override
  public String getContentType() {
    return ContentType.MULTIPART.getHeader();
  }

  @Override
  public boolean isEmpty() {
    return input == null || input.length == 0;
  }

  @Override
  public long getSize() {
    return input.length;
  }

  @NonNull
  @Override
  public byte[] getBytes() throws IOException {
    return input;
  }

  @NonNull
  @Override
  public InputStream getInputStream() throws IOException {
    return new ByteArrayInputStream(input);
  }

  @Override
  public void transferTo(@NonNull File dest) throws IOException, IllegalStateException {
    try (FileOutputStream fos = new FileOutputStream(dest)) {
      fos.write(input);
    }
  }
}
