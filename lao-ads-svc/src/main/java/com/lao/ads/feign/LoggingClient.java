package com.lao.ads.feign;

import com.lao.ads.feign.config.JwtTokenFeignConfig;
import com.lao.ads.feign.dto.response.LogListeningResponse;
import com.lao.core.restful.response.wrapper.BaseResponse;
import java.util.List;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

@FeignClient(
    name = "LAO-LOGGING",
    path = "logging",
    contextId = "loggingClient",
    configuration = {
        JwtTokenFeignConfig.class
    }
)
public interface LoggingClient {

  @GetMapping("/private/logging/listening-status")
  ResponseEntity<BaseResponse<Boolean>> getIsListeningByAudioIdAndUser(
      @RequestParam Integer audioId
  );

  @GetMapping("private/logging/listened-audios")
  ResponseEntity<BaseResponse<List<LogListeningResponse>>> getListeningByAudioId(
      @RequestParam Integer collectionId,
      @RequestParam Integer audioId,
      @RequestParam String contentType,
      @RequestParam Boolean singleItem,
      Pageable pageable
  );
}
