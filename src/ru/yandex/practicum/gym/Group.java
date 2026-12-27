package ru.yandex.practicum.gym;

import ru.yandex.practicum.gym.enums.Age;

/**
 * Класс "Группа".
 */
public class Group {
    //название группы
    private final String title;
    //тип (взрослая или детская)
    private final Age age;
    //длительность (в минутах)
    private final int duration;

    /**
     * Конструктор класса "Группа".
     * @param title Описание.
     * @param age Возрастная группа.
     * @param duration Длительность (в минутах).
     */
    public Group(String title, Age age, int duration) {
        this.title = title;
        this.age = age;
        this.duration = duration;
    }

    /**
     * Геттер для Описания.
     * @return Описание.
     */
    public String getTitle() {
        return title;
    }

    /**
     * Геттер для Категории возраста.
     * @return Категория возраста.
     */
    public Age getAge() {
        return age;
    }

    /**
     * Геттер для Длительности.
     * @return Длительность.
     */
    public int getDuration() {
        return duration;
    }
}
