package transport.model;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

/**
 * Абстрактний базовий клас, що описує загальні характеристики будь-якого вагона.
 */
public abstract class Wagon {
    private static final Logger logger = LogManager.getLogger(Wagon.class);
    private static int globalCounter = 0;

    private int number;
    private int passengers;
    private double baggageWeight;
    private ComfortLevel comfortLevel;

    public Wagon(int passengers, double baggageWeight, ComfortLevel comfortLevel) {
        this.number = ++globalCounter; // Автоматична нумерація
        this.passengers = passengers;
        this.baggageWeight = baggageWeight;
        this.comfortLevel = comfortLevel;
        logger.debug("Створено вагон №{}: [Пас: {}, Вага: {}, Комфорт: {}]",
                number, passengers, baggageWeight, comfortLevel);
    }


    public int getNumber() { return number; }
    public double getBaggageWeight() { return baggageWeight; }
    public int getPassengers() { return passengers; }
    public ComfortLevel getComfortLevel() { return comfortLevel; }



    public void setPassengers(int passengers) {
        logger.info("Вагон №{}: зміна кількості пасажирів з {} на {}", this.number, this.passengers, passengers);
        this.passengers = passengers;
    }

    public void setBaggageWeight(double baggageWeight) {
        logger.info("Вагон №{}: зміна ваги багажу з {} на {}", this.number, this.baggageWeight, baggageWeight);
        this.baggageWeight = baggageWeight;
    }

    public void setComfortLevel(ComfortLevel comfortLevel) {
        logger.info("Вагон №{}: зміна рівня комфорту з {} на {}", this.number, this.comfortLevel, comfortLevel);
        this.comfortLevel = comfortLevel;
    }

    @Override
    public String toString() {
        // Одразу перевіряємо і створюємо змінну pw (Pattern Matching)
        if (this instanceof PassengerWagon pw) {
            return String.format("№%d | Пасажирський | Тип: %s | Пас: %d | Вага: %.1f кг | Комфорт: %s",
                    getNumber(), pw.getWagonType(), getPassengers(), getBaggageWeight(), getComfortLevel());
        } else {
            return String.format("№%d | Вантажний | Вага: %.1f кг",
                    getNumber(), getBaggageWeight());
        }
    }
}