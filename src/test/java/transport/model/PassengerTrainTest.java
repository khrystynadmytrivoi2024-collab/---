package transport.model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.*;

@ExtendWith(MockitoExtension.class)
class PassengerTrainTest {
    private PassengerTrain train;

    @BeforeEach
    void setUp() {
        train = new PassengerTrain("Passenger Test");
    }

    @Test
    @DisplayName("Додавання пасажирського вагону")
    void testAddPassengerWagon() {
        PassengerWagon wagon = new PassengerWagon(WagonType.KUPE, 30, 1000, ComfortLevel.MEDIUM);
        assertTrue(train.addWagon(wagon));
        assertEquals(1, train.getWagons().size());
    }

    @Test
    @DisplayName("Заборона додавання вантажного вагону")
    void testAddFreightWagonToPassengerTrain() {
        FreightWagon wagon = new FreightWagon(15000, "Coal");
        assertFalse(train.addWagon(wagon));
        assertEquals(0, train.getWagons().size());
    }

    @Test
    @DisplayName("Швидке покриття дрібних методів (геттерів та toString)")
    void testCoverageBooster() {
        PassengerWagon wagon = new PassengerWagon(WagonType.KUPE, 30, 1000, ComfortLevel.HIGH);

        // Перевіряє результати
        assertTrue(wagon.getPassengers() > 0);
        assertTrue(wagon.getBaggageWeight() > 0);
        assertNotNull(wagon.getComfortLevel());
        assertNotNull(wagon.toString());

        // Базові перевірки для потяга
        assertNotNull(train.getWagons());
        assertNotNull(train.toString());
    }
}