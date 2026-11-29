package br.com.gbrlo.roomsbook.user.presentation;

import br.com.gbrlo.roomsbook.common.config.WebConfig;
import br.com.gbrlo.roomsbook.user.application.usecase.*;
import br.com.gbrlo.roomsbook.user.domain.exception.UserNotFoundException;
import br.com.gbrlo.roomsbook.user.presentation.controller.UserController;
import io.restassured.http.ContentType;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.context.annotation.Import;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import static io.restassured.module.mockmvc.RestAssuredMockMvc.given;
import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.hasSize;
import static org.mockito.ArgumentMatchers.any;

@WebMvcTest(UserController.class)
@Import(WebConfig.class)
class UserControllerValidationTest {

    private static MockMvc mockMvc;

    @MockitoBean
    private GetAllUsersUseCase getAllUsersUseCase;

    @MockitoBean
    private CreateUserUseCase createUserUseCase;

    @MockitoBean
    private GetUserByIdUseCase getUserByIdUseCase;

    @MockitoBean
    private UpdateUserByIdUseCase updateUserByIdUseCase;

    @MockitoBean
    private DeleteUserByIdUseCase deleteUserByIdUseCase;

    @BeforeAll
    static void setUp(@Autowired MockMvc injectedMockMvc) {
        mockMvc = injectedMockMvc;
    }

    @Test
    void shouldReturn400WhenCreateWithInvalidJson() {
        var requestBody = """
                {
                    "name": "Patrick Houston",
                }
                """;

        given()
                .mockMvc(mockMvc)
                .contentType(ContentType.JSON)
                .body(requestBody)
        .when().post("/api/v1/users")
        .then()
                .statusCode(400)
                .body("instance", equalTo("/api/v1/users"));

        Mockito.verifyNoInteractions(createUserUseCase);
    }

    @Test
    void shouldReturn400WhenCreateWithEmptyBody() {
        var requestBody = """
                {}
                """;

        given()
                .mockMvc(mockMvc)
                .contentType(ContentType.JSON)
                .body(requestBody)
        .when().post("/api/v1/users")
        .then()
                .statusCode(400)
                .body("instance", equalTo("/api/v1/users"))
                .body("errors", hasSize(1))
                .body("errors[0].field", equalTo("name"))
                .body("errors[0].message", equalTo("Name is required"));

        Mockito.verifyNoInteractions(createUserUseCase);
    }

    @Test
    void shouldReturn500WhenSomeExceptionOccurs() {
        Mockito
                .when(getAllUsersUseCase.execute(any()))
                .thenThrow(new RuntimeException("To test exception handler"));
        given()
                .mockMvc(mockMvc).
        when().get("/api/v1/users?size=2&page=0&order.field=name&order.direction=ASCENDING")
            .then()
                .statusCode(500)
                .body("instance", equalTo("/api/v1/users"));
    }

    @Test
    void shouldReturn404WhenUserDoesNotExist() {
        Mockito
                .when(getUserByIdUseCase.execute(1L)).thenThrow(UserNotFoundException.class);

        given()
                .mockMvc(mockMvc).
        when().get("/api/v1/users/{id}", 1)
            .then()
                .statusCode(404)
                .body("instance", equalTo("/api/v1/users/1"));
    }
}