package br.com.gbrlo.roomsbook.security.infrastructure.config;

import br.com.gbrlo.roomsbook.security.infrastructure.jwt.JwtKeyProvider;
import br.com.gbrlo.roomsbook.security.infrastructure.jwt.JwtProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;

import java.nio.file.Files;
import java.nio.file.Path;
import java.security.KeyFactory;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.spec.PKCS8EncodedKeySpec;
import java.security.spec.X509EncodedKeySpec;

@Configuration
@Profile("!test")
public class JwtConfig {

    @Bean
    JwtKeyProvider jwtKeyProvider(JwtProperties jwtProperties) throws Exception {
        var keyFactory = KeyFactory.getInstance("RSA");

        PrivateKey privateKey = keyFactory.generatePrivate(new PKCS8EncodedKeySpec(Files.readAllBytes(
                Path.of(jwtProperties.privateKey())
        )));

        PublicKey publicKey = keyFactory.generatePublic(new X509EncodedKeySpec(Files.readAllBytes(
                Path.of(jwtProperties.publicKey())
        )));

        return new JwtKeyProvider(privateKey, publicKey);
    }
}
