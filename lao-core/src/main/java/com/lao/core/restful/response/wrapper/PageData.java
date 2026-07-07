package com.lao.core.restful.response.wrapper;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.Comparator;
import java.util.LinkedList;
import java.util.List;
import java.util.Optional;
import java.util.function.Function;
import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.RequiredArgsConstructor;
import lombok.experimental.Accessors;
import lombok.val;

/**
 * Override lại Page của Spring, bản thân Page của Spring không hoạt động được khi cache dữ liệu
 * trên Redis vì thiếu các thuộc tính @JsonProperty.
 */
@Getter
@Builder
@Accessors(chain = true)
@JsonIgnoreProperties(ignoreUnknown = true)
@SuppressWarnings("ClassCanBeRecord")
public class PageData<E> {

  private final List<E> content;
  private final Long totalElements;
  private final Integer totalPages;
  private final Boolean hasPrevious;
  private final Boolean hasNext;
  private final Integer number;
  private final Integer size;

  @JsonCreator
  public PageData(
      @JsonProperty("content") List<E> content,
      @JsonProperty("totalElements") Long totalElements,
      @JsonProperty("totalPages") Integer totalPages,
      @JsonProperty("hasPrevious") Boolean hasPrevious,
      @JsonProperty("hasNext") Boolean hasNext,
      @JsonProperty("number") Integer number,
      @JsonProperty("size") Integer size) {
    this.content = content;
    this.totalElements = totalElements;
    this.totalPages = totalPages;
    this.hasPrevious = hasPrevious;
    this.hasNext = hasNext;
    this.number = number;
    this.size = size;
  }

  public static <T> PageData<T> empty() {
    return PageData.<T>builder()
        .content(new LinkedList<>())
        .totalElements(0L)
        .totalPages(0)
        .hasPrevious(false)
        .hasNext(false)
        .build();
  }

  public boolean isEmpty() {
    return content == null || content.isEmpty();
  }

  public <T> PageData<T> map(final Function<E, T> mapper) {
    val newContent = content.stream().map(mapper).toList();
    return PageData.<T>builder()
        .content(newContent)
        .totalElements(totalElements)
        .totalPages(totalPages)
        .hasPrevious(hasPrevious)
        .hasNext(hasNext)
        .number(number)
        .size(size)
        .build();
  }

  public PageData<E> sort(final Comparator<E> comparator) {
    val newContent = content.stream().sorted(comparator).toList();
    return PageData.<E>builder()
        .content(newContent)
        .totalElements(totalElements)
        .totalPages(totalPages)
        .hasPrevious(hasPrevious)
        .hasNext(hasNext)
        .number(number)
        .size(size)
        .build();
  }

  @Getter
  @AllArgsConstructor(access = AccessLevel.PRIVATE)
  public static class PageRequest {

    private final int page;
    private final int size;
    private Sorting sorting;

    public static PageRequest of(final int page, final int size) {
      return new PageRequest(page, size, null);
    }

    public static PageRequest of(final int page, final int size, final Sorting sorting) {
      return new PageRequest(page, size, sorting);
    }

    public static PageRequest of(final PageRequest request) {
      return new PageRequest(request.getPage(), request.getSize(), request.getSorting());
    }

    public PageRequest sort(final Sorting.Order... orders) {
      if (sorting == null) {
        sorting = new Sorting();
      }
      sorting.and(orders);
      return this;
    }

    public List<Sorting.Order> getSortingOrders() {
      return Optional.ofNullable(sorting).map(Sorting::getOrders).orElse(List.of());
    }

    public boolean isUnsorted() {
      return getSortingOrders().isEmpty();
    }
  }

  @Getter
  @NoArgsConstructor(access = AccessLevel.PRIVATE)
  public static class Sorting {

    private final List<Order> orders = new LinkedList<>();

    public static Sorting of(final Order order) {
      return new Sorting().and(order);
    }

    public static Sorting of(final List<Order> orders) {
      val sorting = new Sorting();
      sorting.getOrders().addAll(orders);
      return sorting;
    }

    public Sorting and(final Order... orders) {
      this.orders.addAll(List.of(orders));
      return this;
    }

    @Getter
    @RequiredArgsConstructor(access = AccessLevel.PRIVATE)
    public static class Order {

      private final String property;
      private final Direction direction;

      public static Order asc(final String property) {
        return new Order(property, Direction.ASC);
      }

      public static Order desc(final String property) {
        return new Order(property, Direction.DESC);
      }
    }

    public enum Direction {
      ASC,
      DESC
    }
  }
}
