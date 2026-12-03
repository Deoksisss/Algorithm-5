package ru.chelgu.alg5.ui;

import javafx.event.ActionEvent;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Node;
import javafx.scene.control.Alert;
import javafx.scene.control.ButtonBar;
import javafx.scene.control.ButtonType;
import javafx.scene.control.Dialog;
import javafx.scene.control.DialogPane;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.VBox;
import javafx.stage.Window;
import ru.chelgu.alg5.algorithms.StepSupport;

import java.util.Locale;
import java.util.Optional;

/** Диалоги с единым оформлением. */
public final class Dialogs {
    private Dialogs() {
    }

    public record EdgeInput(double weight, double capacity) {
    }

    public static void error(Window owner, String title, String message) {
        show(owner, Alert.AlertType.ERROR, title, message);
    }

    public static void info(Window owner, String title, String message) {
        show(owner, Alert.AlertType.INFORMATION, title, message);
    }

    public static void warning(Window owner, String title, String message) {
        show(owner, Alert.AlertType.WARNING, title, message);
    }

    public static boolean confirm(Window owner, String title, String message) {
        Alert alert = baseAlert(owner, Alert.AlertType.CONFIRMATION, title, message);
        alert.getButtonTypes().setAll(
                new ButtonType("Продолжить", ButtonBar.ButtonData.OK_DONE),
                new ButtonType("Отмена", ButtonBar.ButtonData.CANCEL_CLOSE)
        );
        return alert.showAndWait().filter(button -> button.getButtonData() == ButtonBar.ButtonData.OK_DONE).isPresent();
    }

    private static void show(Window owner, Alert.AlertType type, String title, String message) {
        Alert alert = baseAlert(owner, type, title, message);
        alert.getButtonTypes().setAll(new ButtonType("Понятно", ButtonBar.ButtonData.OK_DONE));
        alert.showAndWait();
    }

    private static Alert baseAlert(Window owner, Alert.AlertType type, String title, String message) {
        Alert alert = new Alert(type);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        if (owner != null) {
            alert.initOwner(owner);
        }
        style(alert.getDialogPane(), owner);
        return alert;
    }

    public static Optional<EdgeInput> edgeDialog(Window owner, String from, String to,
                                                 boolean askWeight, boolean askCapacity,
                                                 double defaultWeight, double defaultCapacity,
                                                 boolean directed) {
        Dialog<EdgeInput> dialog = new Dialog<>();
        dialog.setTitle("Ребро графа");
        if (owner != null) {
            dialog.initOwner(owner);
        }
        DialogPane pane = dialog.getDialogPane();
        pane.getButtonTypes().addAll(ButtonType.OK, ButtonType.CANCEL);
        style(pane, owner);

        Label heading = Ui.label("Новое ребро " + from + (directed ? " → " : " — ") + to, "dialog-heading");
        Label note = Ui.caption(directed
                ? "Дуга направлена от начальной вершины к конечной."
                : "В неориентированном графе порядок вершин не важен.");
        GridPane grid = new GridPane();
        grid.setHgap(12);
        grid.setVgap(10);
        TextField weightField = field(defaultWeight);
        TextField capacityField = field(defaultCapacity);
        int row = 0;
        if (askWeight) {
            grid.add(Ui.label("Вес ребра", "field-label"), 0, row);
            grid.add(weightField, 1, row++);
        }
        if (askCapacity) {
            grid.add(Ui.label("Пропускная способность", "field-label"), 0, row);
            grid.add(capacityField, 1, row++);
        }
        Label validation = Ui.label("", "validation-label");
        VBox content = new VBox(12, heading, note, grid, validation);
        content.setPadding(new Insets(4, 0, 0, 0));
        pane.setContent(content);

        Node ok = pane.lookupButton(ButtonType.OK);
        ok.addEventFilter(ActionEvent.ACTION, event -> {
            validation.setText("");
            if (askWeight && parse(weightField.getText()) == null) {
                validation.setText("Вес должен быть числом.");
                event.consume();
                weightField.requestFocus();
            } else if (askCapacity && parse(capacityField.getText()) == null) {
                validation.setText("Пропускная способность должна быть числом.");
                event.consume();
                capacityField.requestFocus();
            } else if (askCapacity && parse(capacityField.getText()) < 0) {
                validation.setText("Пропускная способность не может быть отрицательной.");
                event.consume();
                capacityField.requestFocus();
            }
        });
        dialog.setResultConverter(button -> {
            if (button == ButtonType.OK) {
                double weight = askWeight ? parse(weightField.getText()) : defaultWeight;
                double capacity = askCapacity ? parse(capacityField.getText()) : defaultCapacity;
                return new EdgeInput(weight, capacity);
            }
            return null;
        });
        return dialog.showAndWait();
    }

    public static Optional<Double> numberDialog(Window owner, String title, String label, double initial) {
        Dialog<Double> dialog = new Dialog<>();
        dialog.setTitle(title);
        if (owner != null) {
            dialog.initOwner(owner);
        }
        DialogPane pane = dialog.getDialogPane();
        pane.getButtonTypes().addAll(ButtonType.OK, ButtonType.CANCEL);
        style(pane, owner);
        TextField field = field(initial);
        Label validation = Ui.label("", "validation-label");
        VBox content = new VBox(10, Ui.label(label, "field-label"), field, validation);
        content.setPadding(new Insets(8, 0, 0, 0));
        pane.setContent(content);
        Node ok = pane.lookupButton(ButtonType.OK);
        ok.addEventFilter(ActionEvent.ACTION, event -> {
            if (parse(field.getText()) == null) {
                validation.setText("Введите число.");
                event.consume();
            }
        });
        dialog.setResultConverter(button -> button == ButtonType.OK ? parse(field.getText()) : null);
        return dialog.showAndWait();
    }

    private static TextField field(double initial) {
        TextField field = new TextField(StepSupport.num(initial));
        field.getStyleClass().add("dialog-field");
        field.setMaxWidth(Double.MAX_VALUE);
        return field;
    }

    private static Double parse(String text) {
        if (text == null) {
            return null;
        }
        try {
            return Double.parseDouble(text.trim().replace(',', '.'));
        } catch (NumberFormatException ex) {
            return null;
        }
    }

    public static void style(DialogPane pane, Window owner) {
        pane.getStyleClass().add("app-dialog-pane");
        if (owner != null && owner.getScene() != null && !owner.getScene().getStylesheets().isEmpty()) {
            pane.getStylesheets().addAll(owner.getScene().getStylesheets());
        }
        pane.setMinWidth(440);
    }
}
