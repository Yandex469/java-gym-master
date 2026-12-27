package ru.yandex.practicum.gym;

/**
 * Вспомогательный класс для хранения "Тренера"
 * и общего количества его тренировок за неделю.
 */
public class CounterOfTrainings implements Comparable<CounterOfTrainings> {
    private Coach coach;
    private int sessions;

    /**
     * Конструктор класса.
     * @param coach Объект класса "Тренер".
     * @param sessions поле "тренировки".
     */
    public CounterOfTrainings(Coach coach, int sessions) {
        this.coach = coach;
        this.sessions = sessions;
    }

    @Override
    public int compareTo(CounterOfTrainings otherCounterOfTrainings) {
        return Integer.compare(otherCounterOfTrainings.sessions, this.sessions);
    }

    /**
     * Геттер для Тренера.
     * @return Тренер.
     */
    public Coach getCoach() {
        return coach;
    }

    /**
     * Сеттер для Тренера.
     * @param coach Тренер.
     */
    public void setCoach(Coach coach) {
        this.coach = coach;
    }

    /**
     * Геттер для занятий.
     * @return Занятия.
     */
    public int getSessions() {
        return sessions;
    }

    /**
     * Сеттер для занятий.
     * @param sessions Занятия.
     */
    public void setSessions(int sessions) {
        this.sessions = sessions;
    }
}
