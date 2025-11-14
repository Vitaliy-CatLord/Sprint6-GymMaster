public class TrainingSession {

    //группа
    private Group group;
    //тренер
    private Coach coach;
    //день недели
    private DayOfWeek dayOfWeek;
    //время начала занятия
    private TimeOfDay timeOfDay;

    public TrainingSession(Group group, Coach coach, DayOfWeek dayOfWeek, TimeOfDay timeOfDay) {
        this.group = group;
        this.coach = coach;
        this.dayOfWeek = dayOfWeek;
        this.timeOfDay = timeOfDay;
    }

    public Group getGroup() {
        return group;
    }

    public Coach getCoach() {
        return coach;
    }

    public DayOfWeek getDayOfWeek() {
        return dayOfWeek;
    }

    public TimeOfDay getTimeOfDay() {
        return timeOfDay;
    }
    @Override
    public String toString(){
        //в идеале время было бы лучше сделать в стороком формате, но реализация зависит от дальнейших предполагаемых функций
        //ну или прям в формате времени(пока не так хорошо с ним знаком)
        //а то вывод по типу 11:0 не так красив

        return "\n" + timeOfDay.getHours() + ":" + timeOfDay.getMinutes()
                + "\n" + group.getTitle()
                + "\n" + coach.getSurname();
    }
}