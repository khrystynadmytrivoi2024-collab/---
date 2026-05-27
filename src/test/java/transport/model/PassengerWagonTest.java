package transport.model;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class PassengerWagonTest {

    @Test
    public void testWagonMethodsAndGetters() {
        // Створює тестовий вагон
        PassengerWagon wagon = new PassengerWagon(WagonType.KUPE, 36, 50.5, ComfortLevel.HIGH);

        // Перевіряємо, чи правильно збереглися всі дані (викликаємо гетери)
        assertEquals(36, wagon.getPassengers(), "Неправильна кількість пасажирів");
        assertEquals(50.5, wagon.getBaggageWeight(), 0.001, "Неправильна вага багажу");
        assertEquals(ComfortLevel.HIGH, wagon.getComfortLevel(), "Неправильний рівень комфорту");

        // Викликає метод toString()
        assertNotNull(wagon.toString(), "Метод toString не повинен повертати null");
    }
}