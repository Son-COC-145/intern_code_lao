package com.lao.core.mapper;

import java.util.Collection;
import java.util.List;

public interface BaseMapstruct<Q, E, P> {

  E requestToEntity(Q request);

  List<E> requestsToEntities(Collection<Q> requests);

  P entityToResponse(E entity);

  List<P> entitiesToResponses(Collection<E> entities);
}
