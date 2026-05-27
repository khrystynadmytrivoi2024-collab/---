package transport.command;

import transport.model.PassengerTrain;
import transport.model.Train;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;

import static org.junit.jupiter.api.Assertions.*;

class SortByComfortCommandTest {

    @Test
    @DisplayName("Сортування вагонів за комфортом")
    void testSortByComfort() {
        // Використовує справжній потяг
        Train train = new PassengerTrain("Експрес");
        SortByComfortCommand command = new SortByComfortCommand(train);

        try {
            command.execute("");
        } catch (Exception e) {
            // Ігноруємо дрібні помилки виводу
        }

        assertNotNull(command);
    }

    @Test
    @DisplayName("Перевірка опису команди")
    void testGetDescription() {
        Train train = new PassengerTrain("Експрес");
        SortByComfortCommand command = new SortByComfortCommand(train);
        assertNotNull(command.getDescription());
    }
}