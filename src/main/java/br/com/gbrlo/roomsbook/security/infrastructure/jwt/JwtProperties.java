package br.com.gbrlo.roomsbook.security.infrastructure.jwt;

import org.springframework.boot.context.properties.ConfigurationProperties;

import java.util.Optional;

@ConfigurationProperties(prefix = "security.jwt")
public record JwtProperties (String privateKey, String publicKey, Optional<Long> expirationSeconds) {
}