package com.lao.ads.controller;

import com.lao.ads.controller.dto.response.TestResponse;
import com.lao.core.restful.response.wrapper.BaseResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

public interface TestController {

    @GetMapping("/")
    ResponseEntity<BaseResponse<TestResponse>> getTestResponse(@PathVariable String id);
}
