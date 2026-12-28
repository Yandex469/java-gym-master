package ru.yandex.practicum.gym;

import lombok.AccessLevel;
import lombok.experimental.FieldDefaults;
import lombok.Getter;
import lombok.EqualsAndHashCode;
import lombok.AllArgsConstructor;

/**
 * Класс "Тренер".
 */
@Getter
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
@EqualsAndHashCode
@AllArgsConstructor
public class Coach {

    //фамилия
    String surname;
    //имя
    String name;
    //отчество
    String middleName;

}