package ru.yandex.practicum.gym;

import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.experimental.FieldDefaults;
import lombok.Getter;

/**
 * Класс для времени тренировки (часы и минуты).
 */
@Getter
@AllArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class TimeOfDay {
    //часы (от 0 до 23)
    int hours;
    //минуты (от 0 до 59)
    int minutes;
}
