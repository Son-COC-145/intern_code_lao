package com.lao.ads.mapper;

import com.lao.ads.controller.dto.request.TestRequest;
import com.lao.ads.controller.dto.response.TestCustomResponse;
import com.lao.ads.controller.dto.response.TestResponse;
import com.lao.ads.entity.TestEntity;
import com.lao.core.base.mapper.BaseMapper;
import org.mapstruct.AfterMapping;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;

@Mapper(componentModel = "spring", nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
public interface TestMapper extends BaseMapper<TestEntity, TestRequest, TestResponse> {

    TestCustomResponse toCustomResponse(TestEntity entity);

    @AfterMapping
    default void addDomainToUrl(TestEntity entity, @MappingTarget TestCustomResponse response) {
        if (response.getUrl() != null && !response.getUrl().startsWith("http")) {
            String domain = "https://your-domain.com"; // Replace with your actual domain or inject via config
            response.setUrl(domain + response.getUrl());
        }
    }
}
