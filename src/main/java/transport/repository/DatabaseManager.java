package transport.repository;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import transport.model.*;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class DatabaseManager {
    private static final Logger logger = LogManager.getLogger(DatabaseManager.class);
    private static final String URL = "jdbc:sqlite:trains.db";

    public static void initializeDatabase() {
        // Додано колонку wagon_class, щоб розрізняти вантажні і пасажирські
        String createTableSQL = "CREATE TABLE IF NOT EXISTS wagons (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                "wagon_class TEXT NOT NULL, " +
                "type TEXT, " +
                "passengers INTEGER, " +
                "baggage REAL, " +
                "comfort TEXT)";
        try (Connection conn = DriverManager.getConnection(URL);
             Statement stmt = conn.createStatement()) {
            stmt.execute(createTableSQL);
            logger.info("База даних успішно ініціалізована (підтримка всіх вагонів).");
        } catch (SQLException e) {
            logger.error("Критична помилка ініціалізації БД", e);
        }
    }

    // Універсальний метод: він повністю синхронізує БД з поточним складом потяга
    public static void syncWagons(List<Wagon> wagons) {
        String deleteSQL = "DELETE FROM wagons"; // Очищаємо стару базу
        String insertSQL = "INSERT INTO wagons (wagon_class, type, passengers, baggage, comfort) VALUES (?, ?, ?, ?, ?)";

        try (Connection conn = DriverManager.getConnection(URL);
             Statement stmt = conn.createStatement();
             PreparedStatement pstmt = conn.prepareStatement(insertSQL)) {

            stmt.execute(deleteSQL); // Видаляємо застарілі дані

            // Записуємо актуальні дані
            for (Wagon wagon : wagons) {
                if (wagon instanceof PassengerWagon pw) {
                    pstmt.setString(1, "PASSENGER");
                    pstmt.setString(2, pw.getWagonType().name());
                    pstmt.setInt(3, pw.getPassengers());
                    pstmt.setDouble(4, pw.getBaggageWeight());
                    pstmt.setString(5, pw.getComfortLevel().name());
                } else if (wagon instanceof FreightWagon fw) {
                    pstmt.setString(1, "FREIGHT");
                    pstmt.setString(2, "Вантаж");
                    pstmt.setInt(3, 0); // Пасажирів немає
                    pstmt.setDouble(4, fw.getBaggageWeight());
                    pstmt.setString(5, "NONE"); // Комфорту немає
                }
                pstmt.executeUpdate();
            }
            logger.info("БД синхронізовано. Збережено вагонів: {}", wagons.size());
        } catch (SQLException e) {
            logger.error("Помилка синхронізації БД", e);
        }
    }

    public static List<Wagon> loadAllWagons() {
        List<Wagon> wagons = new ArrayList<>();
        String selectSQL = "SELECT * FROM wagons";
        try (Connection conn = DriverManager.getConnection(URL);
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(selectSQL)) {

            while (rs.next()) {
                String wagonClass = rs.getString("wagon_class");
                double baggage = rs.getDouble("baggage");

                if ("PASSENGER".equals(wagonClass)) {
                    WagonType type = WagonType.valueOf(rs.getString("type"));
                    int passengers = rs.getInt("passengers");
                    ComfortLevel comfort = ComfortLevel.valueOf(rs.getString("comfort"));
                    wagons.add(new PassengerWagon(type, passengers, baggage, comfort));
                } else if ("FREIGHT".equals(wagonClass)) {
                    wagons.add(new FreightWagon(baggage, "Вантаж"));
                }
            }
            logger.info("Завантажено {} вагонів з БД.", wagons.size());
        } catch (SQLException e) {
            logger.error("Помилка завантаження даних з БД", e);
        }
        return wagons;
    }
}