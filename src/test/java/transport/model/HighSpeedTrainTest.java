package transport.model;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;

class HighSpeedTrainTest {

    @Test
    @DisplayName("Перевірка гілок HighSpeedTrain")
    void testHighSpeedTrainLogic() {
        HighSpeedTrain hsTrain = new HighSpeedTrain("Швидкісний");

        // Відповідні вагони (мають додатися)
        PassengerWagon wHigh = new PassengerWagon(WagonType.LUX, 20, 800, ComfortLevel.HIGH);
        PassengerWagon wLuxury = new PassengerWagon(WagonType.LUX, 10, 500, ComfortLevel.LUXURY);

        assertTrue(hsTrain.addWagon(wHigh));
        assertTrue(hsTrain.addWagon(wLuxury));

        // Невідповідні вагони (мають бути відхилені - спрацює else)
        PassengerWagon wMedium = new PassengerWagon(WagonType.KUPE, 36, 1200, ComfortLevel.MEDIUM);
        PassengerWagon wLow = new PassengerWagon(WagonType.PLATSKART, 54, 2000, ComfortLevel.LOW);

        assertFalse(hsTrain.addWagon(wMedium));
        assertFalse(hsTrain.addWagon(wLow));

        // Спроба додати вантажний вагон
        FreightWagon fw = new FreightWagon(15000, "Вугілля");
        assertFalse(hsTrain.addWagon(fw));
    }
}