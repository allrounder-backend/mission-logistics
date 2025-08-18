package mission.model;

public class Time {
    private int hour;
    private int minute;
    private int totalMinutes;
    public Time(int hour, int minute) {
        this.hour = hour;
        this.minute = minute;
        this.totalMinutes = hour*60 + minute;
    }
    public Time(int totalMinutes){
        this.totalMinutes = totalMinutes;
        this.hour = totalMinutes / 60;
        this.minute = totalMinutes % 60;
    }

    public int getHour() { return hour; }
    public int getMinute() { return minute; }
    public int getTotalMinutes() { return totalMinutes; }
}
