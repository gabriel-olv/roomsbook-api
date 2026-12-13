package br.com.gbrlo.roomsbook.security.domain.service;

public interface JwtTokenVerifier {

    boolean verify(String token);
}