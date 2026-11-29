package br.com.gbrlo.roomsbook.common.domain.pagination;

public class PaginationException extends RuntimeException {
    public PaginationException(String message) {
        super(message);
    }
}
