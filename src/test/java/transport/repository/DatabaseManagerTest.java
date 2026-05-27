package transport.repository;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import transport.model.ComfortLevel;
import transport.model.PassengerWagon;
import transport.model.FreightWagon;
import transport.model.WagonType;
import transport.model.Wagon;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class DatabaseManagerTest {

    @BeforeAll
    static void setup() {
        // Створюємо або оновлюємо таблицю перед тестами
        DatabaseManager.initializeDatabase();
    }

    @Test
    @DisplayName("Перевірка синхронізації та завантаження з БД (CRUD)")
    void testDatabaseSyncAndLoad() {
        // Створює тестові вагони (один пасажирський, один вантажний)
        PassengerWagon pw = new PassengerWagon(WagonType.KUPE, 40, 1500.0, ComfortLevel.HIGH);
        FreightWagon fw = new FreightWagon(5000.0, "Вантаж");

        List<Wagon> testWagons = new ArrayList<>();
        testWagons.add(pw);
        testWagons.add(fw);

        // Тестує Синхронізацію/Збереження (Create/Update/Delete)
        assertDoesNotThrow(() -> DatabaseManager.syncWagons(testWagons), "Синхронізація не повинна викликати помилок");

        // Тестує Завантаження (Read)
        List<Wagon> loadedWagons = DatabaseManager.loadAllWagons();
        assertNotNull(loadedWagons, "Список вагонів не має бути null");
        assertEquals(2, loadedWagons.size(), "База даних має містити рівно 2 вагони після синхронізації");

        // Тестує Очищення (видалення всіх вагонів через порожній список)
        assertDoesNotThrow(() -> DatabaseManager.syncWagons(new ArrayList<>()), "Очищення бази не повинно викликати помилок");

        // Перевіряє, чи база дійсно очистилася
        List<Wagon> emptyWagons = DatabaseManager.loadAllWagons();
        assertTrue(emptyWagons.isEmpty(), "База даних має бути порожньою після очищення");
    }
}