package transport.model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.*;

@ExtendWith(MockitoExtension.class)
class FreightTrainTest {
    private FreightTrain train;

    @BeforeEach
    void setUp() {
        train = new FreightTrain("Freight Test");
    }

    @Test
    @DisplayName("Додавання вантажного вагону")
    void testAddFreightWagon() {
        FreightWagon wagon = new FreightWagon(15000, "Coal");
        assertTrue(train.addWagon(wagon));
        assertEquals(1, train.getWagons().size());
        assertEquals(15000.0, train.getTotalCargo(), 0.01);
    }

    @Test
    @DisplayName("Заборона додавання пасажирського вагону")
    void testAddPassengerWagonToFreightTrain() {
        PassengerWagon wagon = new PassengerWagon(WagonType.KUPE, 30, 1000, ComfortLevel.MEDIUM);
        assertFalse(train.addWagon(wagon));
        assertEquals(0, train.getWagons().size());
    }
}