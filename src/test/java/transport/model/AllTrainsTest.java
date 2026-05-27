package transport.model;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class AllTrainsTest {

    @Test
    void testFreightTrain() {
        FreightTrain train = new FreightTrain("Вантажний-1");
        FreightWagon fw = new FreightWagon(50000.0, "Вугілля");
        PassengerWagon pw = new PassengerWagon(WagonType.KUPE, 30, 100, ComfortLevel.MEDIUM);

        // Вантажний потяг має приймати вантажні вагони
        assertTrue(train.addWagon(fw));
        // І не приймати пасажирські
        assertFalse(train.addWagon(pw));

        assertNotNull(train.toString());
    }

    @Test
    void testHighSpeedTrain() {
        HighSpeedTrain train = new HighSpeedTrain("Швидкісний-1");
        PassengerWagon lux = new PassengerWagon(WagonType.LUX, 10, 50, ComfortLevel.LUXURY);
        PassengerWagon platzkart = new PassengerWagon(WagonType.KUPE, 50, 200, ComfortLevel.LOW);

        // Швидкісний має приймати тільки високий комфорт
        assertTrue(train.addWagon(lux));
        // І відхиляти низький
        assertFalse(train.addWagon(platzkart));
    }
}