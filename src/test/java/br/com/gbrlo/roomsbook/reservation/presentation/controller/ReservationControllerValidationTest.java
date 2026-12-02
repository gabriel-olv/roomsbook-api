package br.com.gbrlo.roomsbook.reservation.presentation.controller;

import br.com.gbrlo.roomsbook.common.domain.pagination.PageResult;
import br.com.gbrlo.roomsbook.reservation.application.model.ReservationSummary;
import br.com.gbrlo.roomsbook.reservation.application.usecase.*;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

import static io.restassured.module.mockmvc.RestAssuredMockMvc.given;

@WebMvcTest(ReservationController.class)
class ReservationControllerValidationTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private CreateReservationUseCase createReservationUseCase;

    @MockitoBean
    private GetReservationByIdUseCase getReservationByIdUseCase;

    @MockitoBean
    private CompleteReservationUseCase completeReservationUseCase;

    @MockitoBean
    private CancelReservationUseCase cancelReservationUseCase;

    @MockitoBean
    private GetReservationsByRoomIdAndCheckIntervalUseCase getReservationsByRoomIdAndCheckIntervalUseCase;

    @Test
    void shouldThrowWhenCreateReservationWithInvalidJson() {
        var requestBody = """
                {
                    "roomId": null,
                    "userId": null,
                    "interval": null
                }
                """;

        given()
                .mockMvc(mockMvc)
                .contentType(MediaType.APPLICATION_JSON)
                .body(requestBody).
        when()
                .post("/api/v1/reservations")
                .then()
                .statusCode(400);

        Mockito.verifyNoInteractions(createReservationUseCase);
    }

    @Test
    void shouldThrowWhenGetReservationsByRoomIdAndInvalidCheckIn() {
        var parameters = new HashMap<String, Object>();
        parameters.put("roomId", 2);
        parameters.put("checkIn", "1990-01-01T07:00:00");
        parameters.put("minutes", 120);
        parameters.put("order.field", "id");
        parameters.put("order.direction", "ASCENDING");

        given()
                .mockMvc(mockMvc)
                .params(parameters).
        when()
                .get("/api/v1/reservations")
                .then()
                .statusCode(400);

        Mockito.verifyNoInteractions(getReservationsByRoomIdAndCheckIntervalUseCase);
    }

    @Test
    void shouldThrowWhenGetReservationsByRoomIdAndInvalidMinutes() {
        var parameters = new HashMap<String, Object>();
        parameters.put("roomId", 2);
        parameters.put("checkIn", "2027-01-01T07:00:00");
        parameters.put("minutes", 1);
        parameters.put("order.field", "id");
        parameters.put("order.direction", "ASCENDING");

        given()
                .mockMvc(mockMvc)
                .params(parameters).
        when()
                .get("/api/v1/reservations")
                .then()
                .statusCode(400);

        Mockito.verifyNoInteractions(getReservationsByRoomIdAndCheckIntervalUseCase);
    }

    private PageResult<ReservationSummary> getReservationsPageResult() {
        List<ReservationSummary> content = new ArrayList<>(List.of(
                new ReservationSummary(
                        10L,
                        2L, 2L,
                        LocalDateTime.now(),
                        LocalDateTime.of(2027, 1, 1, 7, 0), LocalDateTime.of(2027, 1, 1, 8, 0),
                        "Active"
                ),
                new ReservationSummary(
                        11L,
                        2L, 3L,
                        LocalDateTime.now(),
                        LocalDateTime.of(2027, 1, 1, 8, 0), LocalDateTime.of(2027, 1, 1, 9, 0),
                        "Active"
                )
        ));
        return new PageResult<>(0, 2, 4L, 2, content);
    }
}