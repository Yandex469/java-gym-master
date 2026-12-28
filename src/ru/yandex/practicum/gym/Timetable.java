package ru.yandex.practicum.gym;

import ru.yandex.practicum.gym.enums.DayOfWeek;

import java.util.*;

/**
 * Класс для реализации "Расписания на неделю".
 */
public class Timetable {

    private final Map<DayOfWeek, Map<TimeOfDay, List<TrainingSession>>> timetable =  new HashMap<>();

    /**
     * Добавление новой тренировки в расписание.
     * @param trainingSession Объект класса "Тренировка".
     */
    public void addNewTrainingSession(TrainingSession trainingSession) {
        Comparator<TimeOfDay> comparator = new Comparator<TimeOfDay>() {
            @Override
            public int compare(TimeOfDay timeOfDay1, TimeOfDay timeOfDay2) {
                return Integer.compare((timeOfDay1.getHours() * 60) + timeOfDay1.getMinutes(),
                        (timeOfDay2.getHours() * 60) + timeOfDay2.getMinutes());
            }
        };
        Map<TimeOfDay, List<TrainingSession>> timesForNewTrainings = new TreeMap<>(comparator);
        DayOfWeek day = trainingSession.getDayOfWeek();
        TimeOfDay time = trainingSession.getTimeOfDay();
        List<TrainingSession> newTimeTraining;

        if (!timetable.containsKey(day)) {
            newTimeTraining = new ArrayList<>();
            newTimeTraining.add(trainingSession);

            timesForNewTrainings.put(time, newTimeTraining);
            timetable.put(day, timesForNewTrainings);
        } else if (!timetable.get(day).containsKey(time)) {
            newTimeTraining = new ArrayList<>();
            newTimeTraining.add(trainingSession);

            timetable.get(day).put(time, newTimeTraining);
        } else {
            timetable.get(day).get(time).add(trainingSession);
        }
    }

    /**
     * Возвращает все тренировки по дню.
     * @param dayOfWeek День недели.
     * @return Мапу со всеми тренировками.
     */
    public Map<TimeOfDay, List<TrainingSession>> getTrainingSessionsForDay(DayOfWeek dayOfWeek) {
        return timetable.get(dayOfWeek);
    }

    /**
     * Возвращает все тренировки по определенному дню и времени.
     * @param dayOfWeek Определенный день.
     * @param timeOfDay Определенное время.
     * @return Список со всеми тренировками.
     */
    public List<TrainingSession> getTrainingSessionsForDayAndTime(DayOfWeek dayOfWeek, TimeOfDay timeOfDay) {
        return timetable.get(dayOfWeek).get(timeOfDay);
    }

    /**
     * Считает и возвращает отсортированный в уменьшающейся градации список
     * со всеми тренерами и их тренировками. (Градация высчитывается по кол-ву тренировок).
     * @return Список со всеми тренерами иих тренировками.
     */
    public List<CounterOfTrainings> getCountByCoaches() {
        Map<Coach, Integer> countByCoachesMap = new HashMap<>();

        for (Map<TimeOfDay, List<TrainingSession>> sessionMap : timetable.values()) {
            for (List<TrainingSession> sessions : sessionMap.values()) {
                for (TrainingSession session : sessions) {
                    Coach coach = session.getCoach();
                    if (!countByCoachesMap.containsKey(coach)) {
                        countByCoachesMap.put(coach, 1);
                    } else {
                        int countSessions = countByCoachesMap.get(coach) + 1;
                        countByCoachesMap.put(session.getCoach(), countSessions);
                    }
                }
            }
        }

        List<CounterOfTrainings> countByCoachesList = new ArrayList<>();

        for (Map.Entry<Coach, Integer> entry : countByCoachesMap.entrySet()) {
            Coach coach = entry.getKey();
            int count = entry.getValue();
            CounterOfTrainings counterOfTrainings = new CounterOfTrainings(coach, count);
            countByCoachesList.add(counterOfTrainings);
        }
        Collections.sort(countByCoachesList);
        return countByCoachesList;
    }

}