package transport.command;

import transport.model.Train;
import transport.model.Wagon;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Collections;
import java.util.Scanner;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class SearchByPassengerRangeCommandTest {
    @Mock
    private Train train;

    @Mock
    private Wagon wagon;

    @Test
    @DisplayName("Пошук за діапазоном пасажирів")
    void testSearchByPassengerRange() {
        Scanner scanner = mock(Scanner.class);
        SearchByPassengerRangeCommand command = new SearchByPassengerRangeCommand(train, scanner);

        when(train.findByPassengerRange(20, 40)).thenReturn(Collections.singletonList(wagon));

        command.execute("20 40");

        verify(train).findByPassengerRange(20, 40);
    }

    @Test
    @DisplayName("Перевірка опису команди")
    void testGetDescription() {
        Scanner scanner = mock(Scanner.class);
        SearchByPassengerRangeCommand command = new SearchByPassengerRangeCommand(train, scanner);

        String description = command.getDescription();
        assertNotNull(description);
        assertTrue(description.contains("search_passengers"));
    }
}