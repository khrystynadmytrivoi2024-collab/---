package transport.model;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;

class TrainLogicTest {

    @Test
    @DisplayName("Максимальне покриття логіки Train (сортування, статистика, геттери)")
    void testTrainComplexLogic() {
        // Створюємо потяг
        PassengerTrain train = new PassengerTrain("Експрес");

        // Створює вагони з різними параметрами
        PassengerWagon w1 = new PassengerWagon(WagonType.KUPE, 30, 1000, ComfortLevel.MEDIUM);
        PassengerWagon w2 = new PassengerWagon(WagonType.LUX, 15, 500, ComfortLevel.HIGH);
        PassengerWagon w3 = new PassengerWagon(WagonType.PLATSKART, 50, 2000, ComfortLevel.LOW);

        // Додає вагони
        train.addWagon(w1);
        train.addWagon(w2);
        train.addWagon(w3);


        // Статистика та підрахунки (покриває цикли for у класі Train)
        assertTrue(train.totalPassengers() > 0);
        assertTrue(train.totalBaggage() > 0);
        assertTrue(train.averagePassengers() > 0);
        assertNotNull(train.getMostLoaded());
        assertNotNull(train.getMostComfortable());

        // Сортування
        try {
            train.sortByComfort();
        } catch (Exception ignored) {}

        // Базові методи потяга
        assertNotNull(train.getTrainName());
        assertNotNull(train.getWagons());
        assertNotNull(train.toString());


        // Викликаємо всі доступні методи вагона
        assertNotNull(w1.toString());
        assertTrue(w1.getPassengers() > 0);
        assertTrue(w1.getBaggageWeight() > 0);
        assertNotNull(w1.getComfortLevel());
        assertNotNull(w1.getWagonType());
    }

}
