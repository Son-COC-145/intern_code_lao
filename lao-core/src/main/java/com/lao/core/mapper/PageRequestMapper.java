package com.lao.core.mapper;

import com.lao.core.restful.response.wrapper.PageData;
import com.lao.core.restful.response.wrapper.PageData.Sorting.Direction;
import com.lao.core.util.CollectionUtils;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import lombok.val;
import org.mapstruct.Mapper;
import org.mapstruct.ReportingPolicy;
import org.mapstruct.factory.Mappers;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface PageRequestMapper {

  PageRequestMapper MAPPER = Mappers.getMapper(PageRequestMapper.class);

  default <T> PageData<T> mapToPageData(final Page<T> page) {
    if (page == null) {
      return PageData.empty();
    }

    return PageData.<T>builder()
        .content(page.getContent())
        .number(page.getNumber())
        .size(page.getSize())
        .totalElements(page.getTotalElements())
        .totalPages(page.getTotalPages())
        .hasNext(page.hasNext())
        .hasPrevious(page.hasPrevious())
        .build();
  }

  default Pageable mapToPageable(final PageData.PageRequest request) {
    val sortOpt = mapToSort(request.getSorting());
    return sortOpt.map(orders -> PageRequest.of(request.getPage(), request.getSize(), orders))
        .orElseGet(() -> PageRequest.of(request.getPage(), request.getSize()));
  }

  default Optional<Sort> mapToSort(final PageData.Sorting sorting) {
    if (sorting == null) {
      return Optional.empty();
    }
    val orders = sorting.getOrders().stream().map(o -> {
      if (o.getDirection() == Direction.ASC) {
        return Sort.Order.asc(o.getProperty());
      }
      return Sort.Order.desc(o.getProperty());
    }).toList();
    return Optional.of(Sort.by(orders));
  }

  default Sort convertListToSort(List<String> sortFields) {
    if (CollectionUtils.isEmpty(sortFields)) {
      return Sort.unsorted();
    }
    if ((sortFields.size() == 2) && !sortFields.get(0).contains(",")) {
      return Sort.by(new Sort.Order(Sort.Direction.fromOptionalString(sortFields.get(1))
          .orElse(Sort.DEFAULT_DIRECTION), sortFields.get(0)));
    }
    List<Sort.Order> orders = new ArrayList<>();
    for (String field : sortFields) {
      String[] propertyAndDirection = field.split(",");
      String property = propertyAndDirection[0];
      Sort.Direction direction = Sort.DEFAULT_DIRECTION;
      if (propertyAndDirection.length > 1) {
        String directionString = propertyAndDirection[1];
        direction = Sort.Direction.fromOptionalString(directionString)
            .orElse(Sort.DEFAULT_DIRECTION);
      }
      Sort.Order order = new Sort.Order(direction, property);
      orders.add(order);
    }
    return Sort.by(orders);
  }
}
