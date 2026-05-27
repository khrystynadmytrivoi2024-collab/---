package transport.command;

import transport.model.Train;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Scanner;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class RemoveWagonCommandTest {
    @Mock
    private Train train;

    @Test
    @DisplayName("Видалення вагону за індексом через аргументи")
    void testRemoveWagonWithArgs() {
        Scanner scanner = mock(Scanner.class);
        RemoveWagonCommand command = new RemoveWagonCommand(train, scanner);

       // when(train.removeWagon(0)).thenReturn(true);

        command.execute("0");

        verify(train, times(1)).removeWagon(0);
    }

    @Test
    @DisplayName("Спроба видалення неіснуючого вагону")
    void testRemoveInvalidWagon() {
        Scanner scanner = mock(Scanner.class);
        RemoveWagonCommand command = new RemoveWagonCommand(train, scanner);

       // when(train.removeWagon(5)).thenReturn(false);

        command.execute("5");

        verify(train, times(1)).removeWagon(5);
    }

    @Test
    @DisplayName("Перевірка опису команди")
    void testGetDescription() {
        Scanner scanner = mock(Scanner.class);
        RemoveWagonCommand command = new RemoveWagonCommand(train, scanner);

        String description = command.getDescription();
        assertNotNull(description);
        assertTrue(description.contains("remove"));
        assertTrue(description.contains("Видалити"));
    }
}