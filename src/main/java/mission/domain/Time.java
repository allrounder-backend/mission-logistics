package mission.domain;

import static java.lang.Math.floor;
import static java.lang.Math.round;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Time {
    int hour;
    int minutes;

    public Time(int hour, int minutes) {
        this.hour = hour;
        this.minutes = minutes;
    }

    public static Time parseFromDouble(double time){
        int hour = (int) floor(time);
        int minutes = (int) round(60*(time-hour));
        return new Time(hour, minutes);
    }

    public static Time parseFromString(String timeString){
        Pattern pattern = Pattern.compile("^(?:[0-9]|1[0-9]|2[0-3]):[0-5][0-9]$");
        Matcher matcher = pattern.matcher(timeString);

        String minuteString = matcher.group(2);
        if(minuteString.charAt(0)=='0'){
            minuteString = minuteString.substring(1);
        }

        int hour = Integer.parseInt(matcher.group(1));
        int minutes = Integer.parseInt(minuteString);
        return new Time(hour, minutes);
    }


}
