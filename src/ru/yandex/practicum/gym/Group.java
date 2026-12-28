package ru.yandex.practicum.gym;


import ru.yandex.practicum.gym.enums.Age;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.experimental.FieldDefaults;
import lombok.AllArgsConstructor;

/**
 * Класс "Группа".
 */
@Getter
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
@AllArgsConstructor
public class Group {
    //название группы
    String title;
    //тип (взрослая или детская)
    Age age;
    //длительность (в минутах)
    int duration;
}
