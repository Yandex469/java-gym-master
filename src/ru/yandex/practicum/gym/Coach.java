package ru.yandex.practicum.gym;

import java.util.Objects;

/**
 * Класс "Тренер".
 */
public class Coach {

    //фамилия
    private final String surname;
    //имя
    private final String name;
    //отчество
    private final String middleName;

    /**
     * Конструктор класса с параметрами.
     * @param surname Фамилия.
     * @param name Имя.
     * @param middleName Отчество.
     */
    public Coach(String surname, String name, String middleName) {
        this.surname = surname;
        this.name = name;
        this.middleName = middleName;
    }

    /**
     * Геттер фамилии.
     * @return Фамилия.
     */
    public String getSurname() {
        return surname;
    }

    /**
     * Геттер имени.
     * @return Имя.
     */
    public String getName() {
        return name;
    }

    /**
     * Геттер отчества.
     * @return Отчество.
     */
    public String getMiddleName() {
        return middleName;
    }


    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Coach coach = (Coach) o;
        return Objects.equals(surname, coach.surname)
                && Objects.equals(name, coach.name)
                && Objects.equals(middleName, coach.middleName);
    }

    @Override
    public int hashCode() {
        return Objects.hash(surname, name, middleName);
    }
}