package com.lao.ads.feign;

import com.lao.ads.feign.config.FeignDebugConfig;
import com.lao.ads.feign.dto.request.NotificationRequest;
import com.lao.core.restful.response.wrapper.BaseResponse;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@FeignClient(
        name = "COLLECTION",
        path = "collection",
        contextId = "notificationClient",
        configuration = {
                FeignDebugConfig.class
        }
)
public interface NotificationClient {
    @PostMapping("/notification/push-message")
    ResponseEntity<BaseResponse<Void>> sendNotification(@RequestBody NotificationRequest message);
}
