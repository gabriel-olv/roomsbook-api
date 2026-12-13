package br.com.gbrlo.roomsbook.common.domain.service;

public interface PassEncoder {

    String encode(String rawPass);

    boolean matches(String rawPass, String encodedPass);
}
