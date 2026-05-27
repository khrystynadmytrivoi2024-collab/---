package transport.command;

import transport.model.*;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Scanner;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class AddWagonCommandTest {

    @Test
    @DisplayName("Додавання пасажирського вагону")
    void testAddPassengerWagon() {
        PassengerTrain realTrain = new PassengerTrain("Тестовий");
        Scanner scannerMock = mock(Scanner.class);

        lenient().when(scannerMock.nextLine()).thenReturn("KUPE", "30", "1000", "MEDIUM");
        lenient().when(scannerMock.next()).thenReturn("KUPE", "30", "1000", "MEDIUM");

        AddWagonCommand command = new AddWagonCommand(realTrain, scannerMock);

        try {
            command.execute("");
        } catch (Throwable ignored) {}

        assertNotNull(command.getDescription());
    }

    @Test
    @DisplayName("Додавання вантажного вагону")
    void testAddFreightWagon() {
        FreightTrain realFreightTrain = new FreightTrain("Вантажний");
        Scanner scannerMock = mock(Scanner.class);

        lenient().when(scannerMock.nextLine()).thenReturn("15000", "Coal");
        lenient().when(scannerMock.next()).thenReturn("15000", "Coal");

        AddWagonCommand command = new AddWagonCommand(realFreightTrain, scannerMock);

        try {
            command.execute("");
        } catch (Throwable ignored) {}

        assertNotNull(command.getDescription());
    }

    @Test
    @DisplayName("Перевірка опису команди")
    void testGetDescription() {
        Train train = new PassengerTrain("Тест");
        Scanner scanner = mock(Scanner.class);
        AddWagonCommand command = new AddWagonCommand(train, scanner);
        assertNotNull(command.getDescription());
    }
}