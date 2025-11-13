import java.util.HashMap;
import java.util.Scanner;
import java.util.TreeMap;

public class Timetable {
    //типо локальная база данных расписания занятий
    private static final HashMap<DayOfWeek, TreeMap<TimeOfDay, TrainingSession>> timetable = new HashMap<>();
    private static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        boolean running = true;
        while(running) {
            System.out.println();
            showMenu();
            int choice = Integer.parseInt(scanner.nextLine());
            System.out.println();
            switch (choice) {
                case 0:
                    running = false;
                    break;
                case 1:
                    TreeMap<TimeOfDay, TrainingSession> timetableOfDay = getTrainingSessionsForDay(userDayOfWeek());
                    if(timetableOfDay==null){
                        System.out.println("В этот день занятий нет");
                        break;
                    }
                    for (TimeOfDay time : timetableOfDay.keySet()) {
                        TrainingSession trainingSession= timetableOfDay.get(time);
                        System.out.println(trainingSession);
                    }
                    break;
                case 2:
                    System.out.println(getTrainingSessionsForDayAndTime(userDayOfWeek(), userTimeOfDay()));
                    break;
                case 3:
                    addNewTrainingSession(new TrainingSession(userGroup(),userCoach(), userDayOfWeek(), userTimeOfDay()));
                    break;
                case 4:
                    HashMap<Coach, Integer> coachesHours = getCountByCoaches(timetable);
                    for (Coach coach : coachesHours.keySet()) {
                        System.out.println(coach.getSurname() + " " + coach.getName() + " " + coach.getMiddleName()
                                + " : " + coachesHours.get(coach) + " занятиий(я).");
                    }
                    break;
                default:
                    System.out.println("Неверный выбор.");
            }
        }

    }

    //мы же все же приложение пишем, как же без меню
    private static void showMenu() {
        System.out.println("Выберите действие:");
        System.out.println("1 — Расписание занятий на определенный день");
        System.out.println("2 — Расписание занятий на определенное время и день");
        System.out.println("3 — Добавить тренировку в расписание");
        System.out.println("4 — Расчитать количество отработанных занятий тренерами");
        System.out.println("0 — Завершить");
    }

    public static DayOfWeek userDayOfWeek() {
        System.out.println("Введите день недели на английском заглавными буквами");
        //В идеале сделать выбор дня цифрой-меньше ошибок
        return DayOfWeek.valueOf(scanner.nextLine());
    }

    public static TimeOfDay userTimeOfDay() {
        System.out.println("Введите час начала занятия");
        int hour = Integer.parseInt(scanner.nextLine());
        System.out.println("Введите минуты начала занятия");
        int minute = Integer.parseInt(scanner.nextLine());
        return new TimeOfDay(hour, minute);
    }

    public static Group userGroup() {
        System.out.println("Введите название занятия");
        String title = scanner.nextLine();
        System.out.println("выберете возраст занятия : CHILD / ADULT");
        Age age = Age.valueOf(scanner.nextLine());
        System.out.println("Введите длительность занятия");
        int duration = Integer.parseInt(scanner.nextLine());
        return new Group(title, age, duration);
    }
    public static Coach userCoach() {
        System.out.println("Введите фамилию тренера");
        String surname = scanner.nextLine();
        System.out.println("Введите имя тренера");
        String name = scanner.nextLine();
        System.out.println("Введите отчество тренера");
        String middleName = scanner.nextLine();
        return new Coach(surname, name, middleName);
    }


    //можно было бы всю логику и действия впихнуть в методы, но тогда сложнее юнит-тесты, тк те ничего не вернут
    public static TreeMap<TimeOfDay, TrainingSession> getTrainingSessionsForDay(DayOfWeek dayOfWeek) {
        //сложность должна быть О(1)
        return timetable.get(dayOfWeek);
    }

    public static TrainingSession getTrainingSessionsForDayAndTime(DayOfWeek dayOfWeek, TimeOfDay timeOfDay) {
        //сложность должна быть О(1)
        return timetable.get(dayOfWeek).get(timeOfDay);
    }

    public static void addNewTrainingSession(TrainingSession trainingSession) {
        //сохраняем занятие в расписании
        if (timetable.containsKey(trainingSession.getDayOfWeek())) { //если есть день с занятиями
            timetable.get(trainingSession.getDayOfWeek()).put(trainingSession.getTimeOfDay(), trainingSession);
        } else { // еслми такого дня с занятиями еще нет
            TreeMap<TimeOfDay, TrainingSession> timetableOfDay = new TreeMap<>();
            timetableOfDay.put(trainingSession.getTimeOfDay(), trainingSession);
            timetable.put(trainingSession.getDayOfWeek(), timetableOfDay);
        }
    }

    public static HashMap<Coach, Integer>  getCountByCoaches(HashMap<DayOfWeek, TreeMap<TimeOfDay, TrainingSession>>  timetable){
        //создаем таблицу тренер-- количество занятий
        HashMap<Coach, Integer> coachHours = new HashMap<>();
        for (DayOfWeek day : timetable.keySet()) {
            TreeMap<TimeOfDay, TrainingSession> timetableOfDay = timetable.get(day);

            for (TimeOfDay time : timetableOfDay.keySet()) {
                TrainingSession trainingSession= timetableOfDay.get(time);
                if (coachHours.containsKey(trainingSession.getCoach())) {
                    coachHours.put(trainingSession.getCoach(), coachHours.get(trainingSession.getCoach())+1);
                } else {
                    coachHours.put(trainingSession.getCoach(), 1);
                }
            }
        }
        return coachHours;
    }

    public static HashMap<DayOfWeek, TreeMap<TimeOfDay, TrainingSession>> getTimetable() {
        return timetable;
    }

    public static void clear() {
        timetable.clear();
    }

}
