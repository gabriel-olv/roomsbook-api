package br.com.gbrlo.roomsbook.user.presentation;

import br.com.gbrlo.roomsbook.common.domain.pagination.PageParam;
import br.com.gbrlo.roomsbook.common.domain.pagination.PageParamOrder;
import br.com.gbrlo.roomsbook.common.domain.pagination.PageResult;
import br.com.gbrlo.roomsbook.common.infrastructure.config.WebConfig;
import br.com.gbrlo.roomsbook.user.application.model.UserNew;
import br.com.gbrlo.roomsbook.user.application.model.UserSummary;
import br.com.gbrlo.roomsbook.user.application.model.UserUpdate;
import br.com.gbrlo.roomsbook.user.application.usecase.*;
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

import java.util.ArrayList;
import java.util.List;

import static io.restassured.module.mockmvc.RestAssuredMockMvc.given;
import static org.hamcrest.Matchers.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;

@WebMvcTest(UserController.class)
@Import(WebConfig.class)
class UserControllerTest {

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
    void shouldCreateUser() {
        var requestBody = """
                {
                    "name": "Patrick Houston",
                    "email": "patrick@email.com",
                    "password": "Patrick@123"
                }
                """;

        Mockito
                .when(createUserUseCase.execute(any(UserNew.class)))
                .thenReturn(new UserSummary(1L, "Patrick Houston"));

        given()
                .mockMvc(mockMvc)
                .contentType(ContentType.JSON)
                .body(requestBody)
        .when().post("/api/v1/users")
        .then()
                .statusCode(201)
                .header("location", containsString("/api/v1/users/1"));

        Mockito.verify(createUserUseCase).execute(eq(new UserNew("Patrick Houston", "patrick@email.com", "Patrick@123")));
    }

    @Test
    void shouldGetAllUsers() {
        PageResult<UserSummary> pageResult = getUsersPageResult();
        Mockito
                .when(getAllUsersUseCase.execute(new PageParam(0, 2, PageParamOrder.ascendingByField("name"))))
                .thenReturn(pageResult);
        given()
                .mockMvc(mockMvc).
        when().get("/api/v1/users?size=2&page=0&order.field=name&order.direction=ASCENDING")
            .then()
                .statusCode(200)
                .body("page", equalTo(0))
                .body("size", equalTo(2))
                .body("totalElements", equalTo(4))
                .body("totalPages", equalTo(2))
                .body("content", hasSize(2))
                    .body("content[0].id", equalTo(2))
                    .body("content[0].name", equalTo("Chloe Whitaker"))
                    .body("content[1].id", equalTo(3))
                    .body("content[1].name", equalTo("Jack Sutton"));

        Mockito.verify(getAllUsersUseCase).execute(new PageParam(0, 2, PageParamOrder.ascendingByField("name")));
    }

    private PageResult<UserSummary> getUsersPageResult() {
        List<UserSummary> content = new ArrayList<>(List.of(
                new UserSummary(2L, "Chloe Whitaker"),
                new UserSummary(3L, "Jack Sutton")
        ));
        return new PageResult<>(0, 2, 4L, 2, content);
    }

    @Test
    void shouldGetUserById() {
        Mockito
                .when(getUserByIdUseCase.execute(1L)).thenReturn(new UserSummary(1L, "Patrick Houston"));

        given()
                .mockMvc(mockMvc).
        when().get("/api/v1/users/{id}", 1)
            .then()
                .statusCode(200)
                .body("id", equalTo(1))
                .body("name", equalTo("Patrick Houston"));

        Mockito.verify(getUserByIdUseCase).execute(1L);
    }

    @Test
    void shouldDeleteUser() {
        given()
                .mockMvc(mockMvc).
        when().delete("/api/v1/users/{id}", 1)
            .then()
                .statusCode(204);

        Mockito.verify(deleteUserByIdUseCase).execute(1L);
    }

    @Test
    void shouldUpdateUser() {
        var requestBody = """
                {
                    "name": "Patrick Houston Blue",
                    "email": "houston@email.com",
                    "password": "Houston@123"
                }
                """;
        given()
                .mockMvc(mockMvc)
                .contentType(ContentType.JSON)
                .body(requestBody).
        when().put("/api/v1/users/{id}", 1)
            .then()
                .statusCode(204);

        Mockito.verify(updateUserByIdUseCase).execute(1L, new UserUpdate("Patrick Houston Blue", "houston@email.com", "Houston@123"));
    }
}