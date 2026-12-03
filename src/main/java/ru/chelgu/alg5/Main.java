package ru.chelgu.alg5;

/**
 * Точка входа приложения.
 *
 * Класс намеренно не наследует javafx.application.Application: такой launcher
 * корректно работает и при запуске через Maven, и из IntelliJ IDEA без
 * дополнительных VM-опций.
 */
public final class Main {
    private Main() {
    }

    public static void main(String[] args) {
        GraphLabApp.main(args);
    }
}
