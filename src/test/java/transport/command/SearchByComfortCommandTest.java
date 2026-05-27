package transport.command;

import transport.model.Train;
import transport.model.Wagon;
import transport.model.ComfortLevel;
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
class SearchByComfortCommandTest {
    @Mock
    private Train train;

    @Mock
    private Wagon wagon;

    @Test
    @DisplayName("Пошук за комфортом через аргументи")
    void testSearchByComfortWithArgs() {
        Scanner scanner = mock(Scanner.class);
        SearchByComfortCommand command = new SearchByComfortCommand(train, scanner);

        when(train.searchByComfort(ComfortLevel.HIGH)).thenReturn(Collections.singletonList(wagon));

        command.execute("HIGH");

        verify(train).searchByComfort(ComfortLevel.HIGH);
    }

    @Test
    @DisplayName("Перевірка опису команди")
    void testGetDescription() {
        Scanner scanner = mock(Scanner.class);
        SearchByComfortCommand command = new SearchByComfortCommand(train, scanner);

        String description = command.getDescription();
        assertNotNull(description);
        assertTrue(description.contains("search_comfort"));
    }
}