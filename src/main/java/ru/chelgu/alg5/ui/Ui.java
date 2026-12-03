package ru.chelgu.alg5.ui;

import javafx.scene.Node;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.layout.VBox;

/** Небольшие фабрики элементов и общие настройки оформления. */
public final class Ui {
    public static final String THEME = "/ru/chelgu/alg5/theme.css";

    private Ui() {
    }

    public static Label label(String text, String... styleClasses) {
        Label label = new Label(text);
        label.getStyleClass().addAll(styleClasses);
        return label;
    }

    public static Label title(String text) {
        Label label = new Label(text);
        label.getStyleClass().add("section-title");
        return label;
    }

    public static Label caption(String text) {
        Label label = new Label(text);
        label.getStyleClass().add("caption");
        label.setWrapText(true);
        return label;
    }

    public static VBox card(String styleClass) {
        VBox box = new VBox(12);
        box.getStyleClass().addAll("card", styleClass);
        return box;
    }

    public static javafx.scene.layout.Region spacer() {
        javafx.scene.layout.Region region = new javafx.scene.layout.Region();
        HBoxGrow(region);
        VBoxGrow(region);
        return region;
    }

    private static void HBoxGrow(javafx.scene.layout.Region region) {
        javafx.scene.layout.HBox.setHgrow(region, javafx.scene.layout.Priority.ALWAYS);
    }

    private static void VBoxGrow(javafx.scene.layout.Region region) {
        javafx.scene.layout.VBox.setVgrow(region, javafx.scene.layout.Priority.ALWAYS);
    }

    public static ScrollPane scroll(Node content) {
        ScrollPane scrollPane = new ScrollPane(content);
        scrollPane.setFitToWidth(true);
        scrollPane.setHbarPolicy(ScrollPane.ScrollBarPolicy.NEVER);
        scrollPane.getStyleClass().add("thin-scroll");
        return scrollPane;
    }
}
