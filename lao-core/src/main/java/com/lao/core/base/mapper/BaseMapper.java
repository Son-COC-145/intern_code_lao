package com.lao.core.base.mapper;

import org.mapstruct.MappingTarget;

import java.util.List;

public interface BaseMapper<E, RQ, RS> {

    E toEntity(RQ requestDto);

    RS toResponse(E entity);

    List<E> toEntityList(List<RQ> requestDtoList);

    List<RS> toResponseList(List<E> entityList);

    void update(@MappingTarget E entity, E update);
}