import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.TreeMap;

public class TimetableTest {

    @Test
    void testGetTrainingSessionsForDaySingleSession() {
        Timetable timetable = new Timetable();
        timetable.clear(); //зачищаем таблицу перед тестом, тк та статик
        Group group = new Group("Акробатика для детей", Age.CHILD, 60);
        Coach coach = new Coach("Васильев", "Николай", "Сергеевич");
        TrainingSession singleTrainingSession = new TrainingSession(group, coach,
                DayOfWeek.MONDAY, new TimeOfDay(13, 0));
        timetable.addNewTrainingSession(singleTrainingSession);

        //Проверить, что за понедельник вернулось одно занятие
        Assertions.assertEquals(singleTrainingSession,
                timetable.getTrainingSessionsForDay(DayOfWeek.MONDAY).get(new TimeOfDay(13, 0)));

        //Проверить, что за вторник не вернулось занятий
        Assertions.assertEquals(null, timetable.getTrainingSessionsForDay(DayOfWeek.TUESDAY));
    }

    @Test
    void testGetTrainingSessionsForDayMultipleSessions() {
        Timetable timetable = new Timetable();
        timetable.clear(); //зачищаем таблицу перед тестом, тк та статик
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
        Assertions.assertEquals(1, timetable.getTrainingSessionsForDay(DayOfWeek.MONDAY).size());

        // Проверить, что за четверг вернулось два занятия в правильном порядке: сначала в 13:00, потом в 20:00
        LinkedList<TrainingSession> checkTimetableOfThursday = new LinkedList<>();
        TreeMap<TimeOfDay, TrainingSession> timetableOfThursday = timetable.getTrainingSessionsForDay(DayOfWeek.THURSDAY);
        for (TimeOfDay time : timetableOfThursday.keySet()) {
            //заполняем список занятиями по времени от ранних к поздним
            checkTimetableOfThursday.add(timetableOfThursday.get(time));
        }
        Assertions.assertEquals(13, checkTimetableOfThursday.get(0).getTimeOfDay().getHours());
        Assertions.assertEquals(20, checkTimetableOfThursday.get(1).getTimeOfDay().getHours());

        // Проверить, что за вторник не вернулось занятий
        Assertions.assertEquals(null, timetable.getTrainingSessionsForDay(DayOfWeek.WEDNESDAY));
    }

    @Test
    void testGetTrainingSessionsForDayAndTime() {
        Timetable timetable = new Timetable();
        timetable.clear(); //зачищаем таблицу перед тестом, тк та статик
        Group group = new Group("Акробатика для детей", Age.CHILD, 60);
        Coach coach = new Coach("Васильев", "Николай", "Сергеевич");
        TrainingSession singleTrainingSession = new TrainingSession(group, coach,
                DayOfWeek.MONDAY, new TimeOfDay(13, 0));
        timetable.addNewTrainingSession(singleTrainingSession);

        //Проверить, что за понедельник в 13:00 вернулось одно занятие
        Assertions.assertEquals(singleTrainingSession, timetable.getTrainingSessionsForDayAndTime(DayOfWeek.MONDAY, new TimeOfDay(13, 0)));

        //Проверить, что за понедельник в 14:00 не вернулось занятий
        Assertions.assertEquals(null, timetable.getTrainingSessionsForDayAndTime(DayOfWeek.MONDAY, new TimeOfDay(14, 0)));
    }

    @Test
    void testCoachHoursForNoTrainingSession() {
        Timetable timetable = new Timetable();
        timetable.clear(); //зачищаем таблицу перед тестом, тк та статик
        LinkedHashMap<Coach, Integer> coachHoursCheck = new LinkedHashMap<>();
        HashMap<DayOfWeek, TreeMap<TimeOfDay, TrainingSession>> timetableCheck = timetable.getTimetable();
        //проверяем, что получаемое равно пустой, вновь созданной таблице
        Assertions.assertEquals(coachHoursCheck, timetable.getCountByCoaches(timetableCheck));

    }

    @Test
    void testCoachHoursForOneCoachAndOneTrainingSession() {
        Timetable timetable = new Timetable();
        timetable.clear(); //зачищаем таблицу перед тестом, тк та статик
        Group group = new Group("Акробатика для детей", Age.CHILD, 60);
        Coach coach = new Coach("Васильев", "Николай", "Сергеевич");
        TrainingSession singleTrainingSession = new TrainingSession(group, coach,
                DayOfWeek.MONDAY, new TimeOfDay(13, 0));
        timetable.addNewTrainingSession(singleTrainingSession);
        HashMap<DayOfWeek, TreeMap<TimeOfDay, TrainingSession>> timetableCheck = timetable.getTimetable();

        LinkedHashMap<Coach, Integer> coachHoursCheck = new LinkedHashMap<>();
        coachHoursCheck.put(coach, 1);
        //сверяем таблицу коуч-1 занятие с возвращаемой
        Assertions.assertEquals(coachHoursCheck, timetable.getCountByCoaches(timetableCheck));
    }
    @Test
    void testCoachHoursForTwoCoachAndDifferentNumberOfTrainingSession() {
        Timetable timetable = new Timetable();
        timetable.clear(); //зачищаем таблицу перед тестом, тк та статик
        Group group = new Group("Акробатика для детей", Age.CHILD, 60);
        Coach coach1 = new Coach("Кузнецов", "Николай", "Сергеевич"); //Sergeich
        Coach coach2 = new Coach("Иванов", "Иван", "Петрович"); //Petrovich
        TrainingSession mondayTrainingSession = new TrainingSession(group, coach1, //Sergeich1
                DayOfWeek.MONDAY, new TimeOfDay(13, 0));
        timetable.addNewTrainingSession(mondayTrainingSession);
        TrainingSession tuesdayTrainingSession = new TrainingSession(group, coach2, //Petrovich1
                DayOfWeek.TUESDAY, new TimeOfDay(13, 0));
        timetable.addNewTrainingSession(tuesdayTrainingSession);
        TrainingSession wednesdayTrainingSession = new TrainingSession(group, coach1, //Sergeich2
                DayOfWeek.WEDNESDAY, new TimeOfDay(13, 0));
        timetable.addNewTrainingSession(wednesdayTrainingSession);
        TrainingSession thursdayTrainingSession = new TrainingSession(group, coach2, //Petrovich2
                DayOfWeek.THURSDAY, new TimeOfDay(13, 0));
        timetable.addNewTrainingSession(thursdayTrainingSession);
        TrainingSession fridayTrainingSession = new TrainingSession(group, coach2, //Petrovich3
                DayOfWeek.FRIDAY, new TimeOfDay(13, 0));
        timetable.addNewTrainingSession(fridayTrainingSession);
        // Sergeich - 2, Petrovich - 3
        HashMap<DayOfWeek, TreeMap<TimeOfDay, TrainingSession>> timetableCheck = timetable.getTimetable();

        LinkedHashMap<Coach, Integer> coachHoursCheck = new LinkedHashMap<>();
        coachHoursCheck.put(coach2, 3);  //Petrovich--3
        coachHoursCheck.put(coach1, 2);  // Sergeich --2
        //сравниваем таблицу подсчета вручную с возвращаемой
        Assertions.assertEquals(coachHoursCheck, timetable.getCountByCoaches(timetableCheck));
    }
}
