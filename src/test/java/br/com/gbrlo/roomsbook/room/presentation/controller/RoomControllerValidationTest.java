package br.com.gbrlo.roomsbook.room.presentation.controller;

import br.com.gbrlo.roomsbook.common.infrastructure.config.WebConfig;
import br.com.gbrlo.roomsbook.common.domain.pagination.PageParam;
import br.com.gbrlo.roomsbook.common.domain.pagination.PageParamOrder;
import br.com.gbrlo.roomsbook.common.domain.pagination.PageResult;
import br.com.gbrlo.roomsbook.room.application.model.RoomSummary;
import br.com.gbrlo.roomsbook.room.application.usecase.*;
import br.com.gbrlo.roomsbook.room.domain.exception.RoomNotFoundException;
import io.restassured.http.ContentType;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.context.annotation.Import;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

import static io.restassured.module.mockmvc.RestAssuredMockMvc.given;
import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.hasSize;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.verifyNoInteractions;

@WebMvcTest(RoomController.class)
@Import(WebConfig.class)
class RoomControllerValidationTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private RegisterRoomUseCase registerRoomUseCase;

    @MockitoBean
    private GetAllRoomsUseCase getAllRoomsUseCase;

    @MockitoBean
    private GetRoomByIdUseCase getRoomByIdUseCase;

    @MockitoBean
    private UpdateRoomByIdUseCase updateRoomByIdUseCase;

    @MockitoBean
    private ActivateRoomUseCase activateRoomUseCase;

    @MockitoBean
    private DeactivateRoomUseCase deactivateRoomUseCase;

    @Test
    void shouldThrowWhenInvalidJson() {
        var requestBody = """
                {
                    "name": "Party room"
                    "number": 200
                    "capacity": 500
                }
                """;

        given()
                .mockMvc(mockMvc)
                .contentType(ContentType.JSON)
                .body(requestBody).
        when().post("/api/v1/rooms")
                .then()
                .statusCode(400)
                .body("instance", equalTo("/api/v1/rooms"));
    }

    @Test
    void shouldThrowWhenRequestBodyIsNull() {
        given()
                .mockMvc(mockMvc)
                .contentType(ContentType.JSON).
        when().post("/api/v1/rooms")
                .then()
                .statusCode(400)
                .body("instance", equalTo("/api/v1/rooms"));
    }

    @Test
    void shouldThrowWhenRequestBodyIsEmpty() {
        var requestBody = """
                {}
                """;
        given()
                .mockMvc(mockMvc)
                .contentType(ContentType.JSON)
                .body(requestBody).
        when().post("/api/v1/rooms")
                .then()
                .statusCode(400)
                .body("instance", equalTo("/api/v1/rooms"))
                .body("errors", hasSize(3));
    }

    @Test
    void shouldThrowWhenNotGivenRequiredParams() {
        var params = new HashMap<String, Object>(); // without required param order.field

        var pageResult = getRoomsPageResult();
        Mockito.when(getAllRoomsUseCase.execute(new PageParam(0, 2, PageParamOrder.ascendingByField("id"))))
                .thenReturn(pageResult);

        given()
                .mockMvc(mockMvc)
                .params(params).
        when().get("/api/v1/rooms")
                .then()
                .statusCode(400)
                .body("errors", hasSize(1));

        verifyNoInteractions(getAllRoomsUseCase);
    }

    private PageResult<RoomSummary> getRoomsPageResult() {
        List<RoomSummary> content = new ArrayList<>(List.of(
                new RoomSummary(1L, "Meeting room #01", 101, 50, true),
                new RoomSummary(2L, "Meeting room #02", 102, 50, true)
        ));
        return new PageResult<>(0, 2, 4L, 2, content);
    }

    @Test
    void shouldThrowWhenRoomDoesNotExist() {
        Mockito.when(getRoomByIdUseCase.execute(any(Long.class)))
                .thenThrow(new RoomNotFoundException(1L));

        given()
                .mockMvc(mockMvc).
        when().get("/api/v1/rooms/{id}", 1)
                .then()
                .statusCode(404)
                .body("instance", equalTo("/api/v1/rooms/1"));

        verify(getRoomByIdUseCase).execute(any(Long.class));
    }
}