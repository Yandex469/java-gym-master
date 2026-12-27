package ru.yandex.practicum.gym;

/**
 * Класс для времени тренировки (часы и минуты).
 */
public class TimeOfDay {

    //часы (от 0 до 23)
    private final int hours;
    //минуты (от 0 до 59)
    private final int minutes;

    /**
     * Конструктор класса.
     * @param hours Часы.
     * @param minutes Минуты.
     */
    public TimeOfDay(int hours, int minutes) {
        this.hours = hours;
        this.minutes = minutes;
    }

    /**
     * Геттер для часов.
     * @return часы.
     */
    public int getHours() {
        return hours;
    }

    /**
     * Геттер для минут.
     * @return Минуты.
     */
    public int getMinutes() {
        return minutes;
    }
}
