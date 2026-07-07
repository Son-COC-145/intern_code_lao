package com.lao.ads.controller.impl;

import com.lao.ads.controller.TestController;
import com.lao.ads.controller.dto.response.TestResponse;
import com.lao.ads.service.TestService;
import com.lao.core.restful.response.wrapper.BaseResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping("/test")
public class TestControllerImpl implements TestController {

    private final TestService testService;

    @Override
    public ResponseEntity<BaseResponse<TestResponse>> getTestResponse(String id) {
        return ResponseEntity.ok(BaseResponse.of(testService.getTestById(id)));
    }
}
