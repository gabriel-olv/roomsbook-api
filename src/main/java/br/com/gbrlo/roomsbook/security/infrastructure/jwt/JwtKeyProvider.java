package br.com.gbrlo.roomsbook.security.infrastructure.jwt;

import java.security.PrivateKey;
import java.security.PublicKey;

public record JwtKeyProvider(PrivateKey privateKey, PublicKey publicKey) {
}
