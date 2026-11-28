package br.com.gbrlo.roomsbook.common.infrastructure.util;

import br.com.gbrlo.roomsbook.common.domain.pagination.PageParamDirection;
import br.com.gbrlo.roomsbook.common.domain.pagination.PageParamOrder;
import br.com.gbrlo.roomsbook.common.domain.pagination.PageResult;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Sort;

import java.util.List;
import java.util.function.Function;

public class SpringDataPaginationConverter {

    public static Sort.Direction getSortDirection(PageParamOrder order) {
        return order.direction().equals(PageParamDirection.ASCENDING) ? Sort.Direction.ASC : Sort.Direction.DESC;
    }

    public static <T, R> PageResult<R> pageResultOf(Page<T> page, Function<T, R> mapFunction) {
        List<R> content = page.getContent().stream().map(mapFunction).toList();
        long totalElements = page.getTotalElements();
        int totalPages = page.getTotalPages();
        int elements = page.getNumberOfElements();
        int number = page.getNumber();

        return new PageResult<>(number, elements, totalElements, totalPages, content);
    }
}
