package br.com.gbrlo.roomsbook.room.application.usecase;

import br.com.gbrlo.roomsbook.common.domain.pagination.PageParam;
import br.com.gbrlo.roomsbook.common.domain.pagination.PageParamOrder;
import br.com.gbrlo.roomsbook.common.domain.pagination.PageResult;
import br.com.gbrlo.roomsbook.room.application.model.RoomSummary;
import br.com.gbrlo.roomsbook.room.domain.model.Room;
import br.com.gbrlo.roomsbook.room.domain.repository.RoomRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class GetAllRoomsUseCaseTest {

    @Mock
    private RoomRepository roomRepository;

    @InjectMocks
    private GetAllRoomsUseCase getAllRoomsUseCase;

    @Test
    void shouldGetAllUsers() {
        var rooms = new ArrayList<>(List.of(
                new Room(4L, "Meeting room #04", 104, 10),
                new Room(2L, "Meeting room #02", 102, 10),
                new Room(3L, "Meeting room #03", 103, 10),
                new Room(1L, "Meeting room #01", 101, 10)));
        rooms.sort(Comparator.comparing(Room::getId));
        when(roomRepository.findAll(any(PageParam.class)))
                .thenReturn(new PageResult<>(0, 2, 4L, 2, rooms));

        var summaryPage = getAllRoomsUseCase.execute(new PageParam(0, 2, PageParamOrder.ascendingByField("id")));

        assertNotNull(summaryPage);
        assertThat(summaryPage.content())
                .isNotNull()
                .extracting(RoomSummary::name)
                .containsExactly("Meeting room #01", "Meeting room #02", "Meeting room #03", "Meeting room #04");
    }
}