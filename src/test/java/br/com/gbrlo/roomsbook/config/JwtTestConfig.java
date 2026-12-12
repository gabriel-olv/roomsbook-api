package br.com.gbrlo.roomsbook.config;

import br.com.gbrlo.roomsbook.security.infrastructure.jwt.JwtKeyProvider;
import org.springframework.boot.test.context.TestConfiguration;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Profile;

import java.security.KeyPairGenerator;

@TestConfiguration
@Profile("test")
public class JwtTestConfig {

    @Bean
    JwtKeyProvider jwtKeyProviderTest() throws Exception {
        var generator = KeyPairGenerator.getInstance("RSA");
        generator.initialize(2048);

        var keyPair = generator.generateKeyPair();
        var privateKey = keyPair.getPrivate();
        var publicKey = keyPair.getPublic();

        return new JwtKeyProvider(privateKey, publicKey);
    }
}
