package transport.ui;

import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import transport.model.*;
import transport.repository.DatabaseManager; // ІМПОРТ БД
import java.util.Comparator;
import java.util.List;

public class MainController {
    private static final Logger logger = LogManager.getLogger(MainController.class);

    @FXML private ComboBox<String> trainTypeComboBox;
    @FXML private TextField trainNameField, passengersField, baggageField, searchParam1Field, searchParam2Field;
    @FXML private ComboBox<WagonType> typeComboBox;
    @FXML private ComboBox<ComfortLevel> comfortComboBox;
    @FXML private ComboBox<String> searchTypeComboBox;
    @FXML private Label currentTrainLabel, statsLabel;
    @FXML private ListView<Wagon> wagonListView;
    @FXML private Label sortLabel;

    private Train currentTrain = new PassengerTrain("Експрес");

    @FXML
    public void initialize() {
        DatabaseManager.initializeDatabase();
        currentTrain.getWagons().addAll(DatabaseManager.loadAllWagons());

        trainTypeComboBox.setItems(FXCollections.observableArrayList("Пасажирський", "Вантажний", "Швидкісний"));
        trainTypeComboBox.setValue("Пасажирський");

        // --- ОСЬ ЦЕЙ БЛОК (СЛУХАЧ) ---
        trainTypeComboBox.getSelectionModel().selectedItemProperty().addListener((obs, oldVal, newVal) -> {
            boolean isFreight = "Вантажний".equals(newVal);
            typeComboBox.setVisible(!isFreight);
            passengersField.setVisible(!isFreight);
            comfortComboBox.setVisible(!isFreight);
            trainNameField.clear();

            clearInputs(); // <--- ДОДАТИ РЯДОК ОСЬ ТУТ

            if (sortLabel != null) {
                sortLabel.setText(isFreight ? "Сортувати вагу:" : "Сортувати за комфортом:");
            }
            updateSearchOptions(isFreight);
        });


        typeComboBox.getItems().setAll(WagonType.values());
        comfortComboBox.getItems().setAll(ComfortLevel.values());

        setupComboBoxPrompt(typeComboBox);
        setupComboBoxPrompt(comfortComboBox);

        searchTypeComboBox.getSelectionModel().selectedItemProperty().addListener((o, ov, nv) -> {
            if (nv == null) return;
            boolean doubleFields = nv.contains("пасажир");
            searchParam2Field.setVisible(doubleFields);
            searchParam2Field.setManaged(doubleFields);

            if (doubleFields) {
                searchParam1Field.setPromptText("Мін. пас.");
                searchParam2Field.setPromptText("Макс. пас.");
            } else if (nv.contains("комфорт")) {
                searchParam1Field.setPromptText("Введіть комфорт");
            } else {
                searchParam1Field.setPromptText("Мінімальна вага");
            }
        });

        updateSearchOptions(false);
        updateUI();
    }
    private <T> void setupComboBoxPrompt(ComboBox<T> comboBox) {
        comboBox.setButtonCell(new ListCell<>() {
            @Override
            protected void updateItem(T item, boolean empty) {
                super.updateItem(item, empty);
                if (empty || item == null) {
                    setText(comboBox.getPromptText());
                } else {
                    setText(item.toString());
                }
            }
        });
    }

    private void updateSearchOptions(boolean isFreight) {
        if (isFreight) {
            searchTypeComboBox.setItems(FXCollections.observableArrayList("За мінімальною вагою"));
            searchTypeComboBox.setValue("За мінімальною вагою");
        } else {
            searchTypeComboBox.setItems(FXCollections.observableArrayList(
                    "За діапазоном пасажирів", "За мінімальним багажем", "За рівнем комфорту"));
            searchTypeComboBox.setValue("За діапазоном пасажирів");
        }
    }

    @FXML
    public void handleAddWagon() {
        try {
            double bag = Double.parseDouble(baggageField.getText());
            if (bag < 0) {
                showAlert(Alert.AlertType.ERROR, "Вага не може бути від'ємною!");
                return;
            }

            if (currentTrain instanceof FreightTrain) {
                if (bag > 100000.0) {
                    showAlert(Alert.AlertType.ERROR, "Ліміт вантажопідйомності вантажного вагона — 100 000 кг (100 тонн).");
                    return;
                }
            } else {
                if (bag > 3000.0) {
                    showAlert(Alert.AlertType.ERROR, "Перевантаження! Для пасажирського вагона ліміт ваги багажу — 3000 кг.");
                    return;
                }
            }

            Wagon wagon;
            if (currentTrain instanceof FreightTrain) {
                wagon = new FreightWagon(bag, "Вантаж");
            } else {
                if (typeComboBox.getValue() == null || comfortComboBox.getValue() == null) {
                    showAlert(Alert.AlertType.WARNING, "Будь ласка, обов'язково оберіть тип вагону та комфорт!");
                    return;
                }

                int pass = Integer.parseInt(passengersField.getText());
                WagonType type = typeComboBox.getValue();
                ComfortLevel comfort = comfortComboBox.getValue();

                int maxPass = 0;
                switch (type) {
                    case PLATSKART: maxPass = 54; break;
                    case KUPE: maxPass = 36; break;
                    case BUSINESS: maxPass = 40; break;
                    case LUX: maxPass = 18; break;
                }

                if (pass > maxPass) {
                    showAlert(Alert.AlertType.ERROR, "Для типу вагона " + type + " максимальна кількість пасажирів: " + maxPass);
                    return;
                }

                // --- НОВИЙ ЗАХИСТ ДЛЯ ШВИДКІСНОГО ПОТЯГА НА ЕКРАНІ ---
                if (currentTrain instanceof HighSpeedTrain) {
                    if (type != WagonType.LUX && type != WagonType.BUSINESS) {
                        showAlert(Alert.AlertType.ERROR, "У швидкісний потяг можна додавати лише вагони класу Люкс або Бізнес!");
                        return;
                    }
                    if (comfort == ComfortLevel.LOW || comfort == ComfortLevel.MEDIUM) {
                        showAlert(Alert.AlertType.ERROR, "Для швидкісного потяга рівень комфорту має бути Високий або Люкс!");
                        return;
                    }
                    if (currentTrain.getWagons().size() >= 5) {
                        showAlert(Alert.AlertType.ERROR, "Досягнуто ліміт! Швидкісний потяг не може мати більше 5 вагонів.");
                        return;
                    }
                }

                wagon = new PassengerWagon(type, pass, bag, comfort);
            }

            if (currentTrain.addWagon(wagon)) {
                DatabaseManager.syncWagons(currentTrain.getWagons());
                clearInputs();
                updateUI();
            } else {
                // На випадок, якщо логіка потяга відхилить з іншої причини
                showAlert(Alert.AlertType.ERROR, "Потяг відхилив додавання цього вагона. Перевірте параметри.");
            }
        } catch (Exception e) {
            showAlert(Alert.AlertType.ERROR, "Перевірте правильність введених чисел!");
        }
    }

    @FXML
    public void handleSortAsc() {
        if (currentTrain instanceof FreightTrain) {
            currentTrain.getWagons().sort(Comparator.comparingDouble(Wagon::getBaggageWeight));
        } else {
            currentTrain.getWagons().sort(Comparator.comparing(Wagon::getComfortLevel));
        }
        updateUI();
    }

    @FXML
    public void handleSortDesc() {
        if (currentTrain instanceof FreightTrain) {
            currentTrain.getWagons().sort((w1, w2) -> Double.compare(w2.getBaggageWeight(), w1.getBaggageWeight()));
        } else {
            currentTrain.getWagons().sort((w1, w2) -> Integer.compare(w2.getComfortLevel().ordinal(), w1.getComfortLevel().ordinal()));
        }
        updateUI();
    }

    @FXML
    public void handleSearch() {
        String searchType = searchTypeComboBox.getValue();
        if (searchType == null) return;

        try {
            List<Wagon> results;
            if (searchType.contains("ваг") || searchType.contains("багаж")) {
                double min = Double.parseDouble(searchParam1Field.getText());
                results = currentTrain.searchByMinBaggage(min);
            } else if (searchType.contains("пас")) {
                int min = Integer.parseInt(searchParam1Field.getText());
                int max = Integer.parseInt(searchParam2Field.getText());
                results = currentTrain.findByPassengerRange(min, max);
            } else {
                String input = searchParam1Field.getText().trim().toUpperCase();
                ComfortLevel level = null;
                for (ComfortLevel cl : ComfortLevel.values()) {
                    if (cl.name().equals(input) || cl.toString().toUpperCase().equals(input)) {
                        level = cl; break;
                    }
                }
                if (level == null) {
                    showAlert(Alert.AlertType.WARNING, "Введіть: Низький, Середній, Високий або Люкс");
                    return;
                }
                results = currentTrain.searchByComfort(level);
            }

            if (results.isEmpty()) {
                showAlert(Alert.AlertType.INFORMATION, "Вагонів за такими критеріями не знайдено.");
            }
            wagonListView.getItems().setAll(results);

        } catch (NumberFormatException e) {
            showAlert(Alert.AlertType.WARNING, "Введіть числа у відповідні поля пошуку!");
        }
    }

    @FXML
    public void handleEditWagon() {
        Wagon selected = wagonListView.getSelectionModel().getSelectedItem();
        if (selected != null) {
            try {
                double weight = Double.parseDouble(baggageField.getText());
                if (weight < 0) { showAlert(Alert.AlertType.ERROR, "Вага не може бути від'ємною!"); return; }

                if (currentTrain instanceof FreightTrain) {
                    if (weight > 100000.0) {
                        showAlert(Alert.AlertType.ERROR, "Ліміт вантажопідйомності вантажного вагона — 100 000 кг.");
                        return;
                    }
                } else {
                    if (weight > 3000.0) {
                        showAlert(Alert.AlertType.ERROR, "Ліміт ваги багажу для пасажирського вагона — 3000 кг.");
                        return;
                    }
                }

                if (selected instanceof PassengerWagon pw) {
                    int pass = Integer.parseInt(passengersField.getText());
                    WagonType type = typeComboBox.getValue() != null ? typeComboBox.getValue() : pw.getWagonType();
                    ComfortLevel comfort = comfortComboBox.getValue() != null ? comfortComboBox.getValue() : pw.getComfortLevel();

                    int maxPass = 0;
                    switch (type) {
                        case PLATSKART: maxPass = 54; break;
                        case KUPE: maxPass = 36; break;
                        case BUSINESS: maxPass = 40; break;
                        case LUX: maxPass = 18; break;
                    }

                    if (pass > maxPass) {
                        showAlert(Alert.AlertType.ERROR, "Для типу вагона " + type + " максимальна кількість пасажирів: " + maxPass);
                        return;
                    }

                    // --- ЗАХИСТ ПРИ РЕДАГУВАННІ ДЛЯ ШВИДКІСНОГО ---
                    if (currentTrain instanceof HighSpeedTrain) {
                        if (type != WagonType.LUX && type != WagonType.BUSINESS) {
                            showAlert(Alert.AlertType.ERROR, "У швидкісний потяг можна зберігати лише вагони класу Люкс або Бізнес!");
                            return;
                        }
                        if (comfort == ComfortLevel.LOW || comfort == ComfortLevel.MEDIUM) {
                            showAlert(Alert.AlertType.ERROR, "Для швидкісного потяга рівень комфорту має бути Високий або Люкс!");
                            return;
                        }
                    }

                    pw.setPassengers(pass);
                    pw.setWagonType(type);
                    pw.setComfortLevel(comfort);
                }

                selected.setBaggageWeight(weight);

                DatabaseManager.syncWagons(currentTrain.getWagons());
                clearInputs();
                updateUI();
                wagonListView.refresh();
            } catch (Exception e) { showAlert(Alert.AlertType.ERROR, "Помилка редагування!"); }
        }
    }

    private void clearInputs() {
        passengersField.clear();
        baggageField.clear();
        typeComboBox.setValue(null);
        comfortComboBox.setValue(null);
    }

    @FXML
    public void handleResetSearch() {
        searchParam1Field.clear();
        searchParam2Field.clear();
        updateUI();
    }

    private void updateUI() {
        currentTrainLabel.setText("Потяг: " + currentTrain.getTrainName());
        wagonListView.getItems().setAll(currentTrain.getWagons());
        statsLabel.setText(String.format("Пасажирів: %d | Вага: %.1f кг",
                currentTrain.totalPassengers(), currentTrain.totalBaggage()));
    }

    @FXML public void handleCreateTrain() {
        String type = trainTypeComboBox.getValue();
        String name = trainNameField.getText().isEmpty() ? "Експрес" : trainNameField.getText();
        if ("Вантажний".equals(type)) currentTrain = new FreightTrain(name);
        else if ("Швидкісний".equals(type)) currentTrain = new HighSpeedTrain(name);
        else currentTrain = new PassengerTrain(name);


        clearInputs();

        updateUI();
    }

    @FXML public void handleDeleteWagon() {
        Wagon selected = wagonListView.getSelectionModel().getSelectedItem();
        if (selected != null) {
            currentTrain.getWagons().remove(selected);
            DatabaseManager.syncWagons(currentTrain.getWagons());
            updateUI();
        }
    }

    private void showAlert(Alert.AlertType t, String m) {
        Alert alert = new Alert(t, m);
        alert.setHeaderText(null);
        alert.showAndWait();
    }
}