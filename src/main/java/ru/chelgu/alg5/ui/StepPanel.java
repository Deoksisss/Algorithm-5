package ru.chelgu.alg5.ui;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.layout.FlowPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.VBox;
import ru.chelgu.alg5.model.Step;

import java.util.List;

/** Правая панель с пошаговым текстовым описанием и состоянием алгоритма. */
public final class StepPanel extends VBox {
    private final ScrollPane scroll;
    private final VBox content = new VBox(14);
    private final Label counter = Ui.label("ШАГ 00 / 00", "step-counter");
    private final Label algorithm = Ui.label("ВИЗУАЛИЗАЦИЯ", "eyebrow");
    private final Label title = Ui.label("Алгоритм не запущен", "step-title");
    private final Label banner = Ui.label("", "step-banner");
    private final Label description = Ui.label("", "step-description");
    private final VBox variables = new VBox(6);
    private final VBox pseudocode = new VBox(3);
    private final VBox table = new VBox(0);
    private final Label log = Ui.label("", "trace-label");
    private final Label footnote = Ui.label("", "footnote-label");
    private final VBox summary = new VBox(6);
    private final VBox sections = new VBox(15);
    public StepPanel(String placeholder) {
        getStyleClass().add("step-panel");
        setSpacing(10);
        title.setWrapText(true);
        banner.setWrapText(true);
        description.setWrapText(true);
        footnote.setWrapText(true);
        log.setWrapText(true);
        summary.getStyleClass().add("summary");
        HBox header = new HBox(10, algorithm, Ui.spacer(), counter);
        header.setAlignment(Pos.CENTER_LEFT);
        header.getStyleClass().add("step-panel-header");
        content.getChildren().addAll(title, banner, description, sections);
        content.setPadding(new Insets(2, 2, 8, 2));
        scroll = new ScrollPane(content);
        scroll.setFitToWidth(true);
        scroll.getStyleClass().add("step-scroll");
        VBox.setVgrow(scroll, Priority.ALWAYS);
        getChildren().addAll(header, scroll);
        showPlaceholder("Готово к запуску", placeholder);
    }

    public void showPlaceholder(String heading, String text) {
        algorithm.setText("ВИЗУАЛИЗАЦИЯ");
        counter.setText("ШАГ 00 / 00");
        title.setText(heading);
        banner.setVisible(false);
        banner.setManaged(false);
        description.setText(text);
        description.setVisible(true);
        description.setManaged(true);
        sections.getChildren().clear();
        summary.getChildren().clear();
        summary.setVisible(false);
        summary.setManaged(false);
        scroll.setVvalue(0);
    }

    public void showStep(Step step, int index, int total, String algorithmName, List<String> pseudocodeCode, boolean last) {
        algorithm.setText(algorithmName == null || algorithmName.isBlank() ? "ВИЗУАЛИЗАЦИЯ" : algorithmName.toUpperCase());
        counter.setText(String.format("ШАГ %02d / %02d", index + 1, total));
        title.setText(step.getTitle());
        description.setText(step.getDescription());
        description.setVisible(true);
        description.setManaged(true);

        String bannerText = step.getBanner();
        banner.setText(bannerText);
        banner.setVisible(bannerText != null && !bannerText.isBlank());
        banner.setManaged(banner.isVisible());

        sections.getChildren().clear();
        if (!step.getVariables().isEmpty()) {
            variables.getChildren().clear();
            for (Step.Variable variable : step.getVariables()) {
                Label name = Ui.label(variable.name(), "variable-name");
                Label value = Ui.label(variable.value(), "variable-value");
                value.setWrapText(true);
                HBox row = new HBox(8, name, Ui.spacer(), value);
                row.setAlignment(Pos.CENTER_LEFT);
                row.getStyleClass().add("variable-row");
                variables.getChildren().add(row);
            }
            sections.getChildren().add(section("ПАРАМЕТРЫ", variables));
        }

        if (pseudocodeCode != null && !pseudocodeCode.isEmpty()) {
            pseudocode.getChildren().clear();
            List<String> code = pseudocodeCode;
            for (int i = 0; i < code.size(); i++) {
                Label line = Ui.label(code.get(i), "code-line");
                line.setWrapText(true);
                line.setMaxWidth(Double.MAX_VALUE);
                if (i + 1 == step.getCodeLine()) {
                    line.getStyleClass().add("code-line-active");
                }
                pseudocode.getChildren().add(line);
            }
            sections.getChildren().add(section("ПСЕВДОКОД", pseudocode));
        }

        if (step.getTableHeaders().length > 0 && !step.getTableRows().isEmpty()) {
            table.getChildren().clear();
            table.getChildren().add(buildTable(step.getTableHeaders(), step.getTableRows()));
            sections.getChildren().add(section("ТАБЛИЦА СОСТОЯНИЯ", table));
        }

        if (step.getLog() != null && !step.getLog().isBlank()) {
            log.setText(step.getLog());
            sections.getChildren().add(section("ТРАССИРОВКА", log));
        }

        footnote.setText(step.getFootnote());
        boolean hasFootnote = step.getFootnote() != null && !step.getFootnote().isBlank();
        footnote.setVisible(hasFootnote);
        footnote.setManaged(hasFootnote);
        if (hasFootnote) {
            sections.getChildren().add(footnote);
        }

        summary.getChildren().clear();
        if (last && step.getBanner() != null && !step.getBanner().isBlank()) {
            summary.getChildren().addAll(
                    Ui.label("ИТОГ АЛГОРИТМА", "eyebrow"),
                    Ui.label(step.getBanner(), "summary-value")
            );
            summary.setVisible(true);
            summary.setManaged(true);
            sections.getChildren().add(0, summary);
        } else {
            summary.setVisible(false);
            summary.setManaged(false);
        }
        scroll.setVvalue(0);
    }

    private VBox section(String titleText, javafx.scene.Node body) {
        VBox box = new VBox(7);
        box.getStyleClass().add("step-section");
        box.getChildren().addAll(Ui.label(titleText, "eyebrow"), body);
        return box;
    }

    private GridPane buildTable(String[] headers, List<String[]> rows) {
        GridPane grid = new GridPane();
        grid.getStyleClass().add("state-table");
        for (int column = 0; column < headers.length; column++) {
            Label header = Ui.label(headers[column], "table-header");
            header.setMaxWidth(Double.MAX_VALUE);
            GridPane.setHgrow(header, Priority.ALWAYS);
            grid.add(header, column, 0);
        }
        for (int row = 0; row < rows.size(); row++) {
            String[] values = rows.get(row);
            for (int column = 0; column < headers.length; column++) {
                Label cell = Ui.label(column < values.length ? values[column] : "", "table-cell");
                cell.setMaxWidth(Double.MAX_VALUE);
                cell.setWrapText(true);
                GridPane.setHgrow(cell, Priority.ALWAYS);
                grid.add(cell, column, row + 1);
            }
        }
        return grid;
    }
}
