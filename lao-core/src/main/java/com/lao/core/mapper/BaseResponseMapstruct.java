package com.lao.core.mapper;

import java.util.Collection;
import java.util.List;

public interface BaseResponseMapstruct<E, P> {

  P entityToResponse(E entity);

  List<P> entitiesToResponses(Collection<E> entities);
}
