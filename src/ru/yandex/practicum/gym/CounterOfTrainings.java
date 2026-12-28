package ru.yandex.practicum.gym;

import lombok.AccessLevel;
import  lombok.Getter;
import lombok.Setter;
import lombok.experimental.FieldDefaults;
import lombok.AllArgsConstructor;

/**
 * Вспомогательный класс для хранения "Тренера"
 * и общего количества его тренировок за неделю.
 */
@Getter
@Setter
@FieldDefaults(level = AccessLevel.PRIVATE)
@AllArgsConstructor
public class CounterOfTrainings implements Comparable<CounterOfTrainings> {
    Coach coach;
    int sessions;

    @Override
    public int compareTo(CounterOfTrainings otherCounterOfTrainings) {
        return Integer.compare(otherCounterOfTrainings.sessions, this.sessions);
    }
}
