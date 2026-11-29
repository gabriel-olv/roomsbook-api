package br.com.gbrlo.roomsbook.common.domain.pagination;

public record PageParamOrder(String field, PageParamDirection direction) {

    public PageParamOrder {
        if (field == null) {
            throw new PaginationException("Pagination order.field cannot be null.");
        }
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
