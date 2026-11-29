package br.com.gbrlo.roomsbook.common.domain.pagination;

import jakarta.validation.constraints.NotBlank;

public record PageParamOrder(
        @NotBlank(message = "Pagination order.field is required")
        String field,
        PageParamDirection direction) {

    public PageParamOrder {
        if (direction == null) {
            direction = PageParamDirection.ASCENDING;
        }
    }

    public static PageParamOrder ascendingByField(String field) {
        return new PageParamOrder(field, PageParamDirection.ASCENDING);
    }

    public static PageParamOrder descendingByField(String field) {
        return new PageParamOrder(field, PageParamDirection.DESCENDING);
    }
}
