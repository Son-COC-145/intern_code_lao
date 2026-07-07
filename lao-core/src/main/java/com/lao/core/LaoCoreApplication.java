package com.lao.core;

import com.lao.core.util.legacy.LinkUtil;
import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication(scanBasePackages = "com.lao")
public class LaoCoreApplication {

  @Value("${vas.video.shareLink:#{'http://myclip.vn/video/@VIDEOID@/@SLUG@'}}")
  String shareLink;

  @Value("${vas.video.domain:#{'http://ct.viettel.vn/cms/ephr'}}")
  String domain;

  @Value("${vas.previewFile:#{'P001.png'}}")
  String previewFile;

  @Value("${vas.firstFrameFile:#{'sv_001.jpg'}}")
  String firstFrameFile;

  @Value("${vas.image_size.default:#{'_320_320'}}")
  String imgSize;

  @PostConstruct
  public void init() {
    LinkUtil.init(domain, shareLink, previewFile, firstFrameFile, imgSize);
  }
}
