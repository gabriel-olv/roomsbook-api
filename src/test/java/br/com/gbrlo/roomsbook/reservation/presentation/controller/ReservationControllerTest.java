package br.com.gbrlo.roomsbook.reservation.presentation.controller;

import br.com.gbrlo.roomsbook.common.domain.pagination.PageParam;
import br.com.gbrlo.roomsbook.common.domain.pagination.PageResult;
import br.com.gbrlo.roomsbook.reservation.application.model.CheckInterval;
import br.com.gbrlo.roomsbook.reservation.application.model.ReservationNew;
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
import static org.hamcrest.Matchers.*;
import static org.mockito.ArgumentMatchers.any;

@WebMvcTest(ReservationController.class)
class ReservationControllerTest {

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
    void shouldCreateReservation() {
        var requestBody = """
                {
                    "roomId": 2,
                    "userId": 2,
                    "interval": {
                        "checkIn": "2027-01-01T07:00:00",
                        "minutes": 60
                    }
                }
                """;

        Mockito.when(createReservationUseCase.execute(any(ReservationNew.class)))
                .thenReturn(new ReservationSummary(
                        10L,
                        2L, 2L,
                        LocalDateTime.now(),
                        LocalDateTime.of(2027, 1, 1, 7, 0), LocalDateTime.of(2027, 1, 1, 8, 0),
                        "Active"
                ));

        given()
                .mockMvc(mockMvc)
                .contentType(MediaType.APPLICATION_JSON)
                .body(requestBody).
        when()
                .post("/api/v1/reservations")
                .then()
                .statusCode(201)
                .header("location", containsString("/api/v1/reservations/10"));

        Mockito.verify(createReservationUseCase).execute(any(ReservationNew.class));
    }

    @Test
    void shouldGetReservationById() {
        Mockito.when(getReservationByIdUseCase.execute(any(Long.class)))
                .thenReturn(new ReservationSummary(
                        10L,
                        2L, 2L,
                        LocalDateTime.now(),
                        LocalDateTime.of(2027, 1, 1, 7, 0), LocalDateTime.of(2027, 1, 1, 8, 0),
                        "Active"
                ));

        given()
                .mockMvc(mockMvc).
        when().get("/api/v1/reservations/10")
                .then()
                .statusCode(200)
                .body("id", equalTo(10))
                .body("status", equalTo("Active"));

        Mockito.verify(getReservationByIdUseCase).execute(any(Long.class));
    }

    @Test
    void shouldCompleteReservation() {
        given()
                .mockMvc(mockMvc).
        when().patch("/api/v1/reservations/10/complete")
                .then()
                .statusCode(204);

        Mockito.verify(completeReservationUseCase).execute(any(Long.class));
    }

    @Test
    void shouldCancelReservation() {
        given()
                .mockMvc(mockMvc).
                when().patch("/api/v1/reservations/10/cancel")
                .then()
                .statusCode(204);

        Mockito.verify(cancelReservationUseCase).execute(any(Long.class));
    }

    @Test
    void shouldGetReservationsByRoomIdAndCheckInterval() {
        var pageResult = getReservationsPageResult();
        Mockito.when(getReservationsByRoomIdAndCheckIntervalUseCase.execute(
                any(Long.class), any(CheckInterval.class), any(PageParam.class))
        ).thenReturn(pageResult);

        var parameters = new HashMap<String, Object>();
        parameters.put("roomId", 2);
        parameters.put("checkIn", "2027-01-01T07:00:00");
        parameters.put("minutes", 120);
        parameters.put("order.field", "id");
        parameters.put("order.direction", "ASCENDING");

        given()
                .mockMvc(mockMvc)
                .params(parameters).
        when()
                .get("/api/v1/reservations")
                .then()
                .statusCode(200)
                .body("page", equalTo(0))
                .body("size", equalTo(2))
                .body("totalElements", equalTo(4))
                .body("totalPages", equalTo(2))
                    .body("content", hasSize(2))
                    .body("content[0].id", equalTo(10))
                    .body("content[0].userId", equalTo(2))
                    .body("content[1].id", equalTo(11))
                    .body("content[1].userId", equalTo(3));

        Mockito.verify(getReservationsByRoomIdAndCheckIntervalUseCase).execute(
                any(Long.class), any(CheckInterval.class), any(PageParam.class)
        );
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