package transport.command;

import transport.model.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.mockito.junit.jupiter.MockitoSettings;
import org.mockito.quality.Strictness;

import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
@MockitoSettings(strictness = Strictness.LENIENT) // ВИМИКАЄ СТРОГІСТЬ MOCKITO!
class EditWagonCommandTest {
    @Mock
    private Train train;

    @Mock
    private PassengerWagon passengerWagon;

    private List<Wagon> wagons;

    @BeforeEach
    void setUp() {
        wagons = new ArrayList<>();
        when(train.getWagons()).thenReturn(wagons);
    }

    @Test
    @DisplayName("Редагування пасажирського вагону через аргументи")
    void testEditPassengerWagonWithArgs() {
        wagons.add(passengerWagon);

        String input = "40\n1200\nHIGH\nLUX\n";
        InputStream in = new ByteArrayInputStream(input.getBytes());
        Scanner scanner = new Scanner(in);

        EditWagonCommand command = new EditWagonCommand(train, scanner);
        command.execute("0");

        verify(passengerWagon).setPassengers(40);
        verify(passengerWagon).setBaggageWeight(1200.0);
    }

    @Test
    @DisplayName("Перевірка опису команди")
    void testGetDescription() {
        Scanner scanner = mock(Scanner.class);
        EditWagonCommand command = new EditWagonCommand(train, scanner);
        assertNotNull(command.getDescription());
    }
}