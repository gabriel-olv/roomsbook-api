package br.com.gbrlo.roomsbook.common.domain.pagination;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;

public record PageParam(
        Integer page,
        Integer size,
        @Valid
        @NotNull(message = "Pagination order is required")
        PageParamOrder order) {

    public PageParam {
        if (page == null) {
            page = 0;
        }
        if (page < 0) {
            throw new PaginationException("Page must be positive.");
        }
        if (size == null) {
            size = 10;
        }
        if (order == null) {
            order = new PageParamOrder(null, null);
        }
    }
}
