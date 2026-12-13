package br.com.gbrlo.roomsbook.security.infrastructure.jwt;

import br.com.gbrlo.roomsbook.security.domain.model.AuthenticationUser;
import br.com.gbrlo.roomsbook.security.domain.service.JwtTokenGenerator;
import br.com.gbrlo.roomsbook.security.domain.service.JwtTokenVerifier;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import org.springframework.stereotype.Service;

import java.sql.Date;
import java.time.Instant;

@Service
public class JwtService implements JwtTokenGenerator, JwtTokenVerifier {

    private final JwtKeyProvider jwtKeyProvider;
    private final JwtProperties jwtProperties;

    public JwtService(JwtKeyProvider jwtKeyProvider, JwtProperties jwtProperties) {
        this.jwtKeyProvider = jwtKeyProvider;
        this.jwtProperties = jwtProperties;
    }

    @Override
    public String generate(AuthenticationUser authenticationUser) {
        var now = Instant.now();
        return Jwts.builder()
                .subject(authenticationUser.getEmail())
                .expiration(Date.from(now.plusSeconds(
                        jwtProperties.expirationSeconds()
                                .orElse(15 * 60L)
                )))
                .notBefore(Date.from(now))
                .signWith(jwtKeyProvider.privateKey())
                .compact();
    }

    @Override
    public boolean verify(String token) {
        try {
            Jwts.parser()
                    .verifyWith(jwtKeyProvider.publicKey())
                    .build()
                    .parseSignedClaims(token);
            return true;
        } catch (Exception ex) {
            return false;
        }
    }

    public Claims getClaims(String token) {
        try {
            return Jwts
                    .parser()
                    .verifyWith(jwtKeyProvider.publicKey())
                    .build()
                    .parseSignedClaims(token)
                    .getPayload();
        } catch (Exception ex) {
            return null;
        }
    }
}
