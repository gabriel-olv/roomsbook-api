package br.com.gbrlo.roomsbook.security.presentation.controller;

import br.com.gbrlo.roomsbook.config.JwtTestConfig;
import br.com.gbrlo.roomsbook.config.TestcontainersConfig;
import br.com.gbrlo.roomsbook.security.domain.service.JwtTokenVerifier;
import br.com.gbrlo.roomsbook.user.infrastructure.persistence.UserJpaEntity;
import br.com.gbrlo.roomsbook.user.infrastructure.persistence.UserJpaRepository;
import io.restassured.http.ContentType;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.server.LocalServerPort;
import org.springframework.context.annotation.Import;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.test.context.ActiveProfiles;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.notNullValue;
import static org.junit.jupiter.api.Assertions.assertTrue;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@Import({TestcontainersConfig.class, JwtTestConfig.class})
@ActiveProfiles("test")
class AuthenticationControllerTest {

    @LocalServerPort
    private Integer port;

    @Autowired
    private UserJpaRepository userJpaRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private JwtTokenVerifier jwtTokenVerifier;

    @BeforeEach
    void setUp() {
        userJpaRepository.deleteAll();

        userJpaRepository.save(new UserJpaEntity(null,
                "Dev Oliver",
                "dev.oliver@email.com",
                passwordEncoder.encode("123"))
        );
    }

    @Test
    void shouldAuthenticateWithValidUserCredentials() {
        var request = """
                {
                    "email": "dev.oliver@email.com",
                    "password": "123"
                }""";

        var token = (String) given()
                .port(port)
                .contentType(ContentType.JSON)
                .body(request)
        .when()
                .post("/api/v1/auth")
        .then()
                .statusCode(200)
                .body("token", notNullValue())
                .body("type", equalTo("Bearer"))
                .extract()
                .path("token");

        assertTrue(jwtTokenVerifier.verify(token));
    }

    @Test
    void shouldReturnUnauthorizedWhenCredentialsAreInvalid() {
        var request = """
                {
                    "email": "dev.oliver@email.com",
                    "password": "321"
                }""";

        given()
                .port(port)
                .contentType(ContentType.JSON)
                .body(request)
        .when()
                .post("/api/v1/auth")
        .then()
                .statusCode(401);
    }

    @Test
    void shouldAuthenticateRequestWithValidToken() {
        var request = """
                {
                    "email": "dev.oliver@email.com",
                    "password": "123"
                }""";

        var token = (String) given()
                .port(port)
                .contentType(ContentType.JSON)
                .body(request)
                .when()
                .post("/api/v1/auth")
                .then()
                .statusCode(200)
                .body("token", notNullValue())
                .body("type", equalTo("Bearer"))
                .extract()
                .path("token");

        given()
                .port(port)
                .header("Authorization", "Bearer "+token)
                .when()
                .get("/api/v1/rooms?order.field=name")
                .then()
                .statusCode(200);
    }

    @Test
    void shouldReturnUnauthorizedWhenInvalidToken() {

        given()
                .port(port)
                .header("Authorization", "Bearer invalid.jwt.token")
                .when()
                .get("/api/v1/rooms?order.field=name")
                .then()
                .statusCode(401);
    }
}