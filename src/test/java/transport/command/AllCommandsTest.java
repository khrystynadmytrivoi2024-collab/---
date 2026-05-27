package transport.command;

import org.junit.jupiter.api.Test;
import transport.model.*;
import java.util.Scanner;
import static org.junit.jupiter.api.Assertions.*;

class AllCommandsTest {

    @Test
    void testCommandCreation() {
        PassengerTrain train = new PassengerTrain("Тест-Потяг");

        // Створює "фейковий" Scanner, який імітує введення тексту з консолі
        Scanner dummyScanner = new Scanner("1\n");

        // Тестує створення команди видалення (передає потяг і сканнер)
        RemoveWagonCommand removeCmd = new RemoveWagonCommand(train, dummyScanner);

        // Просто перевіряє, що об'єкт команди успішно створився
        assertNotNull(removeCmd);
    }
}