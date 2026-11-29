package br.com.gbrlo.roomsbook.common.domain.pagination;

import java.util.List;
import java.util.function.Function;

public record PageResult<T>(Integer page, Integer size, Long totalElements, Integer totalPages, List<T> content) {
    
    public static <T, O> PageResult<O> parse(PageResult<T> page, Function<T, O> function) {
        List<O> content = page.content().stream().map(function).toList();
        return new PageResult<>(page.page(), page.size(), page.totalElements(), page.totalPages(), content);
    } 
}
