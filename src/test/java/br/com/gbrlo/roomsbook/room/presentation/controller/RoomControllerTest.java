package br.com.gbrlo.roomsbook.room.presentation.controller;

import br.com.gbrlo.roomsbook.common.infrastructure.config.WebConfig;
import br.com.gbrlo.roomsbook.common.domain.pagination.PageParam;
import br.com.gbrlo.roomsbook.common.domain.pagination.PageParamOrder;
import br.com.gbrlo.roomsbook.common.domain.pagination.PageResult;
import br.com.gbrlo.roomsbook.room.application.model.RoomNew;
import br.com.gbrlo.roomsbook.room.application.model.RoomSummary;
import br.com.gbrlo.roomsbook.room.application.model.RoomUpdate;
import br.com.gbrlo.roomsbook.room.application.usecase.*;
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
import static org.hamcrest.Matchers.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;

@WebMvcTest(RoomController.class)
@Import(WebConfig.class)
class RoomControllerTest {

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
    void shouldRegisterRoom() {
        var requestBody = """
                {
                    "name": "Party room",
                    "number": 200,
                    "capacity": 500
                }
                """;
        Mockito.when(registerRoomUseCase.execute(any(RoomNew.class)))
                .thenReturn(new RoomSummary(1L, "Party room", 200, 500, true));

        given()
                .mockMvc(mockMvc)
                .contentType(ContentType.JSON)
                .body(requestBody).
        when().post("/api/v1/rooms")
                .then()
                .statusCode(201)
                .header("location", containsString("/api/v1/rooms/1"));
    }

    @Test
    void shouldGetAllRooms() {
        var params = new HashMap<String, Object>();
        params.put("page", 0);
        params.put("size", 2);
        params.put("order.field", "id");
        params.put("order.direction", "ASCENDING");

        var pageResult = getRoomsPageResult();
        Mockito.when(getAllRoomsUseCase.execute(new PageParam(0, 2, PageParamOrder.ascendingByField("id"))))
                .thenReturn(pageResult);

        given()
                .mockMvc(mockMvc)
                .params(params).
        when().get("/api/v1/rooms")
                .then()
                .statusCode(200)
                .body("page", equalTo(0))
                .body("size", equalTo(2))
                .body("totalElements", equalTo(4))
                .body("totalPages", equalTo(2))
                .body("content", hasSize(2))
                .body("content[0].id", equalTo(1))
                .body("content[0].name", equalTo("Meeting room #01"))
                .body("content[1].id", equalTo(2))
                .body("content[1].name", equalTo("Meeting room #02"));

        verify(getAllRoomsUseCase).execute(any(PageParam.class));
    }

    private PageResult<RoomSummary> getRoomsPageResult() {
        List<RoomSummary> content = new ArrayList<>(List.of(
                new RoomSummary(1L, "Meeting room #01", 101, 50, true),
                new RoomSummary(2L, "Meeting room #02", 102, 50, true)
        ));
        return new PageResult<>(0, 2, 4L, 2, content);
    }

    @Test
    void shouldGetRoomById() {
        Mockito.when(getRoomByIdUseCase.execute(any(Long.class)))
                .thenReturn(new RoomSummary(1L, "Overnight room", 500, 3, true));

        given()
                .mockMvc(mockMvc).
        when().get("/api/v1/rooms/{id}", 1)
                .then()
                .statusCode(200)
                .body("name", equalTo("Overnight room"));

        verify(getRoomByIdUseCase).execute(any(Long.class));
    }

    @Test
    void shouldUpdateRoomById() {
        var requestBody = """
                {
                    "name": "Overnight room #01"
                }
                """;
        given()
                .mockMvc(mockMvc)
                .contentType(ContentType.JSON)
                .body(requestBody).
        when().put("/api/v1/rooms/{id}", 1)
                .then()
                .statusCode(204);

        verify(updateRoomByIdUseCase).execute(any(Long.class), any(RoomUpdate.class));
    }

    @Test
    void shouldActiveRoomById() {
        given()
                .mockMvc(mockMvc).
        when().patch("/api/v1/rooms/{id}/activate", 1)
                .then()
                .statusCode(204);

        verify(activateRoomUseCase).execute(any(Long.class));
    }

    @Test
    void shouldDeactivateRoomById() {
        given()
                .mockMvc(mockMvc).
        when().delete("/api/v1/rooms/{id}", 1)
                .then()
                .statusCode(204);

        verify(deactivateRoomUseCase).execute(any(Long.class));
    }
}