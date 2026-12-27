package ru.yandex.practicum.gym;

import ru.yandex.practicum.gym.enums.DayOfWeek;

/**
 * Класс "Тренировка".
 */
public class TrainingSession {

    //группа
    private final Group group;
    //тренер
    private final Coach coach;
    //день недели
    private final DayOfWeek dayOfWeek;
    //время начала занятия
    private final TimeOfDay timeOfDay;

    /**
     * Конструктор класса.
     * @param group Группа.
     * @param coach Тренер.
     * @param dayOfWeek День недели.
     * @param timeOfDay Время.
     */
    public TrainingSession(Group group, Coach coach, DayOfWeek dayOfWeek, TimeOfDay timeOfDay) {
        this.group = group;
        this.coach = coach;
        this.dayOfWeek = dayOfWeek;
        this.timeOfDay = timeOfDay;
    }

    /**
     * Геттер группы.
     * @return Группа.
     */
    public Group getGroup() {
        return group;
    }

    /**
     * Геттер тренера.
     * @return Тренер.
     */
    public Coach getCoach() {
        return coach;
    }

    /**
     * Геттер дня недели.
     * @return День недели.
     */
    public DayOfWeek getDayOfWeek() {
        return dayOfWeek;
    }

    /**
     * Геттер времени.
     * @return Время.
     */
    public TimeOfDay getTimeOfDay() {
        return timeOfDay;
    }
}
