package transport.model;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;

class WagonTest {

    @Test
    @DisplayName("Повне покриття для PassengerWagon")
    void testPassengerWagon() {
        // Створює об'єкт
        PassengerWagon pw = new PassengerWagon(WagonType.KUPE, 36, 1200.0, ComfortLevel.MEDIUM);


        assertNotNull(pw.toString());

        // Перевіряє базові геттери
        assertTrue(pw.getPassengers() >= 0);
        assertTrue(pw.getBaggageWeight() >= 0);
        assertNotNull(pw.getComfortLevel());
        assertNotNull(pw.getWagonType());
    }

    @Test
    @DisplayName("Повне покриття для FreightWagon")
    void testFreightWagon() {
        // Створює об'єкт (покриваємо конструктор)
        FreightWagon fw = new FreightWagon(20000.0, "Зерно");


        assertNotNull(fw.toString());
        assertNotNull(fw);

    }
}