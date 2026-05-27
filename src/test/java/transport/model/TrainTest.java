package transport.model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.junit.jupiter.MockitoExtension;



import static org.junit.jupiter.api.Assertions.*;

@ExtendWith(MockitoExtension.class)
class TrainTest {
    private PassengerTrain passengerTrain;

    @BeforeEach
    void setUp() {
        passengerTrain = new PassengerTrain("Test Passenger Train");
    }

    @Test
    @DisplayName("Додавання вагону до пасажирського потяга")
    void testAddWagonToPassengerTrain() {
        PassengerWagon wagon = new PassengerWagon(WagonType.KUPE, 30, 1000, ComfortLevel.MEDIUM);
        assertTrue(passengerTrain.addWagon(wagon));
        assertEquals(1, passengerTrain.getWagons().size());
    }

    @Test
    @DisplayName("Загальна кількість пасажирів")
    void testTotalPassengers() {
        passengerTrain.addWagon(new PassengerWagon(WagonType.KUPE, 30, 1000, ComfortLevel.MEDIUM));
        passengerTrain.addWagon(new PassengerWagon(WagonType.LUX, 20, 800, ComfortLevel.HIGH));

        assertEquals(50, passengerTrain.totalPassengers());
    }
}