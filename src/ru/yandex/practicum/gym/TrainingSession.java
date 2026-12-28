package ru.yandex.practicum.gym;

import ru.yandex.practicum.gym.enums.DayOfWeek;
import lombok.AllArgsConstructor;
import lombok.experimental.FieldDefaults;
import lombok.Getter;
import lombok.AccessLevel;

/**
 * Класс "Тренировка".
 */
@Getter
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
@AllArgsConstructor
public class TrainingSession {

    //группа
    Group group;
    //тренер
    Coach coach;
    //день недели
    DayOfWeek dayOfWeek;
    //время начала занятия
    TimeOfDay timeOfDay;

}
