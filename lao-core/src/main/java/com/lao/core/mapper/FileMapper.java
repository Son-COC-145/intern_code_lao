package com.lao.core.mapper;

import com.lao.core.dto.FileDetail;
import java.io.File;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.Optional;
import org.apache.commons.io.FileUtils;
import org.apache.commons.io.FilenameUtils;
import org.apache.logging.log4j.util.Strings;
import org.mapstruct.Mapper;
import org.mapstruct.ReportingPolicy;
import org.springframework.web.multipart.MultipartFile;

@Mapper(
    componentModel = "spring",
    unmappedTargetPolicy = ReportingPolicy.IGNORE
)
public interface FileMapper {

  default FileDetail map(final MultipartFile file) throws IOException {
    return FileDetail.builder()
        .name(FilenameUtils.getBaseName(file.getOriginalFilename()))
        .extension(Optional
            .ofNullable(FilenameUtils.getExtension(file.getOriginalFilename()))
            .orElse(Strings.EMPTY))
        .fullName(file.getOriginalFilename())
        .size(file.getSize())
        .content(ByteBuffer.wrap(file.getBytes()))
        .build();
  }

  default FileDetail map(final File file) throws IOException {
    return FileDetail.builder()
        .name(FilenameUtils.getBaseName(file.getName()))
        .extension(Optional
            .of(FilenameUtils.getExtension(file.getName()))
            .orElse(Strings.EMPTY))
        .fullName(file.getName())
        .size(FileUtils.sizeOf(file))
        .content(ByteBuffer.wrap(FileUtils.readFileToByteArray(file)))
        .build();
  }
}
