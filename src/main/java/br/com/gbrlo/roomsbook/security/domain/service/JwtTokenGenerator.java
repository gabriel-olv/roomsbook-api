package br.com.gbrlo.roomsbook.security.domain.service;

import br.com.gbrlo.roomsbook.security.domain.model.AuthenticationUser;

public interface JwtTokenGenerator {

    String generate(AuthenticationUser authenticationUser);
}
