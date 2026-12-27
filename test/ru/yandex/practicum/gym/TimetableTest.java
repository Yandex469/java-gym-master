package ru.yandex.practicum.gym;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import ru.yandex.practicum.gym.enums.Age;
import ru.yandex.practicum.gym.enums.DayOfWeek;

import java.util.Iterator;
import java.util.List;
import java.util.Set;

/**
 * Класс тестов для "Расписания на неделю".
 */
public class TimetableTest {
    Timetable timetable;

    @BeforeEach
    public void beforeEach() {
        timetable = new Timetable();
    }

    /**
     * Проверяет получение расписания при добавлении одного занятия.
     * В понедельник должно быть одно занятие,
     * а для вторника метод должен вернуть null.
     */
    @Test
    void testGetTrainingSessionsForDaySingleSession() {

        Group group = new Group("Акробатика для детей", Age.CHILD, 60);
        Coach coach = new Coach("Васильев", "Николай", "Сергеевич");
        TrainingSession singleTrainingSession = new TrainingSession(group, coach,
                DayOfWeek.MONDAY, new TimeOfDay(13, 0));

        timetable.addNewTrainingSession(singleTrainingSession);
        //Проверка одного занятия у одного тренера в понедельник.
        Assertions.assertEquals(1, timetable
                .getTrainingSessionsForDay(DayOfWeek.MONDAY).size());
        //Проверка того, что во вторник нет занятий.
        Assertions.assertNull(timetable.getTrainingSessionsForDay(DayOfWeek.TUESDAY));
    }

    /**
     * Проверяет корректность получения расписания за разные дни недели,
     * хронологический порядок занятий и возврат null
     * для дня без занятий.
     */
    @Test
    void testGetTrainingSessionsForDayMultipleSessions() {

        Coach coach = new Coach("Васильев", "Николай", "Сергеевич");

        Group groupAdult = new Group("Акробатика для взрослых", Age.ADULT, 90);
        TrainingSession thursdayAdultTrainingSession = new TrainingSession(groupAdult, coach,
                DayOfWeek.THURSDAY, new TimeOfDay(20, 0));

        timetable.addNewTrainingSession(thursdayAdultTrainingSession);

        Group groupChild = new Group("Акробатика для детей", Age.CHILD, 60);
        TrainingSession mondayChildTrainingSession = new TrainingSession(groupChild, coach,
                DayOfWeek.MONDAY, new TimeOfDay(13, 0));
        TrainingSession thursdayChildTrainingSession = new TrainingSession(groupChild, coach,
                DayOfWeek.THURSDAY, new TimeOfDay(13, 0));
        TrainingSession saturdayChildTrainingSession = new TrainingSession(groupChild, coach,
                DayOfWeek.SATURDAY, new TimeOfDay(10, 0));

        timetable.addNewTrainingSession(mondayChildTrainingSession);
        timetable.addNewTrainingSession(thursdayChildTrainingSession);
        timetable.addNewTrainingSession(saturdayChildTrainingSession);

        // Проверить, что за понедельник вернулось одно занятие
        Assertions.assertEquals(1, timetable
                .getTrainingSessionsForDayAndTime(DayOfWeek.MONDAY, new TimeOfDay(13, 0)).size());
        //Для четверга, что там два занятия.
        Assertions.assertEquals(2, timetable
                .getTrainingSessionsForDay(DayOfWeek.THURSDAY).size());
        Set<TimeOfDay> timeOfDays = timetable.getTrainingSessionsForDay(DayOfWeek.THURSDAY).keySet();
        Iterator<TimeOfDay> iterator = timeOfDays.iterator();

        //Для четверга, что там вернулось два занятия в правильном порядке.
        TimeOfDay firstTimeOfDay = iterator.next();
        TimeOfDay secondTimeOfDay = iterator.next();

        Assertions.assertTrue((firstTimeOfDay.getHours() * 60) + firstTimeOfDay.getMinutes()
                <= (secondTimeOfDay.getHours() * 60) + secondTimeOfDay.getMinutes());
        //Для вторника, что там null.
        Assertions.assertNull(timetable.getTrainingSessionsForDay(DayOfWeek.TUESDAY));
    }

    /**
     * Проверяет получение занятий по дню недели и времени,
     * а также возврат null при отсутствии занятий
     * в указанное время.
     */
    @Test
    void testGetTrainingSessionsForDayAndTime() {

        Group group = new Group("Акробатика для детей", Age.CHILD, 60);
        Coach coach = new Coach("Васильев", "Николай", "Сергеевич");
        TrainingSession singleTrainingSession = new TrainingSession(group, coach,
                DayOfWeek.MONDAY, new TimeOfDay(13, 0));

        timetable.addNewTrainingSession(singleTrainingSession);

        //Проверить, что за понедельник в 13:00 вернулось одно занятие
        //Проверить, что за понедельник в 14:00 не вернулось занятий
        Assertions.assertEquals(1, timetable
                .getTrainingSessionsForDayAndTime(DayOfWeek.MONDAY, new TimeOfDay(13, 0)).size());
        Assertions.assertNull(timetable
                .getTrainingSessionsForDayAndTime(DayOfWeek.MONDAY, new TimeOfDay(14, 0)));
    }

    /**
     * Проверяет правильность подсчёта количества тренировок каждого
     * тренера за неделю и сортировку результатов по убыванию
     * количества тренировок.
     */
    @Test
    void testGetCountByCoachesForWeek() {
        Group firstGroup = new Group("Акробатика для взрослых", Age.ADULT, 90);
        Group secondGroup = new Group("Акробатика для детей", Age.CHILD, 60);

        Coach firstCoach = new Coach("Васильев", "Николай", "Сергеевич");
        Coach secondCoach = new Coach("Петров", "Степан", "Васильевич");

        TrainingSession monday = new TrainingSession(firstGroup, firstCoach,
                DayOfWeek.MONDAY, new TimeOfDay(13, 0));
        TrainingSession wednesday = new TrainingSession(firstGroup, firstCoach,
                DayOfWeek.WEDNESDAY, new TimeOfDay(12, 25));
        TrainingSession friday = new TrainingSession(firstGroup, firstCoach,
                DayOfWeek.FRIDAY, new TimeOfDay(11, 55));

        TrainingSession tuesday = new TrainingSession(secondGroup, secondCoach,
                DayOfWeek.TUESDAY, new TimeOfDay(15, 0));
        TrainingSession thursday = new TrainingSession(secondGroup, secondCoach,
                DayOfWeek.THURSDAY, new TimeOfDay(17, 30));
        TrainingSession saturday = new TrainingSession(secondGroup, secondCoach,
                DayOfWeek.SATURDAY, new TimeOfDay(11, 0));
        TrainingSession sunday = new TrainingSession(secondGroup, secondCoach,
                DayOfWeek.SUNDAY, new TimeOfDay(19, 10));

        timetable.addNewTrainingSession(monday);
        timetable.addNewTrainingSession(tuesday);
        timetable.addNewTrainingSession(wednesday);
        timetable.addNewTrainingSession(thursday);
        timetable.addNewTrainingSession(friday);
        timetable.addNewTrainingSession(saturday);
        timetable.addNewTrainingSession(sunday);

        List<CounterOfTrainings> result = timetable.getCountByCoaches();
        //Для проверки правильного наличия тренировок у двух тренеров за неделю.
        for (CounterOfTrainings counterOfTrainings : result) {
            if (counterOfTrainings.getCoach().equals(firstCoach)) {
                Assertions.assertEquals(3, counterOfTrainings.getSessions());
            } else {
                Assertions.assertEquals(4, counterOfTrainings.getSessions());
            }
        }

        //Проверка на правильный порядок
        CounterOfTrainings counterOfTrainings1 = result.get(0);
        CounterOfTrainings counterOfTrainings2 = result.get(1);
        Assertions.assertTrue(counterOfTrainings1.getSessions() >  counterOfTrainings2.getSessions());
    }

    /**
     * Проверяет, что при отсутствии тренировок в расписании
     * метод возвращает пустой список.
     */
    @Test
    void testGetCountByCoachesEmptyTimetable() {
        Assertions.assertEquals(0,  timetable.getCountByCoaches().size());
    }

    /**
     * Проверяет, что разные объекты тренера с одинаковыми ФИО
     * учитываются как один тренер, а количество их тренировок
     * за неделю суммируется.
     */
    @Test
    void testGetCountByCoachesEqualCoaches() {
        Coach firstCoach = new Coach("Васильев", "Николай", "Сергеевич");
        Coach secondCoach = new Coach("Васильев", "Николай", "Сергеевич");

        Group firstGroup = new Group("Акробатика для взрослых", Age.ADULT, 90);
        Group secondGroup = new Group("Акробатика для детей", Age.CHILD, 60);

        TrainingSession monday = new TrainingSession(firstGroup, firstCoach,
                DayOfWeek.MONDAY, new TimeOfDay(13, 0));
        TrainingSession wednesday = new TrainingSession(firstGroup, firstCoach,
                DayOfWeek.WEDNESDAY, new TimeOfDay(12, 25));

        TrainingSession tuesday = new TrainingSession(secondGroup, secondCoach,
                DayOfWeek.TUESDAY, new TimeOfDay(15, 0));
        TrainingSession thursday = new TrainingSession(secondGroup, secondCoach,
                DayOfWeek.THURSDAY, new TimeOfDay(17, 30));

        timetable.addNewTrainingSession(monday);
        timetable.addNewTrainingSession(wednesday);
        timetable.addNewTrainingSession(thursday);
        timetable.addNewTrainingSession(tuesday);

        //Проверка на то, что два одинаковых тренера - это один тренер.
        List<CounterOfTrainings> trainingSessionsList = timetable.getCountByCoaches();
        int countCoaches = trainingSessionsList.size();
        Assertions.assertEquals(1, countCoaches);

        int countSessions = trainingSessionsList.getFirst().getSessions();
        Assertions.assertEquals(4, countSessions);

        Assertions.assertEquals(firstCoach, trainingSessionsList.getFirst().getCoach());
    }
}
