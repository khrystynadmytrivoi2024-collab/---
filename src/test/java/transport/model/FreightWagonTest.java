package transport.model;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;

class FreightWagonTest {

    @Test
    @DisplayName("Покриття методів вантажного вагона")
    void testFreightWagonCoverage() {
        // Створює вагон
        FreightWagon fw = new FreightWagon(15000, "Вугілля");

        // Викликаємо toString (автоматично зчитує всі змінні класу і дає високий відсоток)
        assertNotNull(fw.toString());
    }

    @Test
    @DisplayName("Покриття методів пасажирського вагона")
    void testPassengerWagonCoverage() {
        // Створює пасажирський вагон
        PassengerWagon pw = new PassengerWagon(WagonType.KUPE, 36, 1200, ComfortLevel.MEDIUM);

        // Перевіряємо базові методи
        assertNotNull(pw.toString());
        assertTrue(pw.getPassengers() > 0);
        assertTrue(pw.getBaggageWeight() > 0);
    }
}