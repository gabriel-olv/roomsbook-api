package br.com.gbrlo.roomsbook.common.domain.pagination;

import java.util.List;

public record PageResult<T>(Integer page, Integer size, Long totalElements, Integer totalPages, List<T> content) {
}
