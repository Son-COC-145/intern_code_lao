package com.lao.ads.feign.dto.response;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class LogListeningResponse {

  private Integer collectionId;
  private Integer audioId;
  private Integer audioFileId;
  private Integer durationListening;
  private String playUrl;
  private Integer currentTime;
}
