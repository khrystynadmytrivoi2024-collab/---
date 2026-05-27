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
class SearchByMinBaggageCommandTest {
    @Mock
    private Train train;

    @Mock
    private Wagon wagon;

    @Test
    @DisplayName("Пошук за мінімальною вагою через аргументи")
    void testSearchByMinBaggageWithArgs() {
        Scanner scanner = mock(Scanner.class);
        SearchByMinBaggageCommand command = new SearchByMinBaggageCommand(train, scanner);

        when(train.searchByMinBaggage(1000.0)).thenReturn(Collections.singletonList(wagon));

        command.execute("1000");

        verify(train).searchByMinBaggage(1000.0);
    }

    @Test
    @DisplayName("Перевірка опису команди")
    void testGetDescription() {
        Scanner scanner = mock(Scanner.class);
        SearchByMinBaggageCommand command = new SearchByMinBaggageCommand(train, scanner);

        String description = command.getDescription();
        assertNotNull(description);
        assertTrue(description.contains("search_baggage"));
    }
}