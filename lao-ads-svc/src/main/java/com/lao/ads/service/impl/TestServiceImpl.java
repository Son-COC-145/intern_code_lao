package com.lao.ads.service.impl;

import com.lao.ads.controller.dto.response.TestResponse;
import com.lao.ads.enums.ErrorCode;
import com.lao.ads.mapper.TestMapper;
import com.lao.ads.repository.TestRepository;
import com.lao.ads.service.TestService;
import com.lao.core.exception.core.ValidationException;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
public class TestServiceImpl implements TestService {

    private final TestRepository testRepository;
    private final TestMapper testMapper;

    @Override
    public TestResponse getTestById(String id) {
        return testRepository.findById(id)
                .map(testMapper::toResponse)
                .orElseThrow(() -> new ValidationException(ErrorCode.NO_DATA_FOUND));
    }
}
