package time;

public class Time {

    public static void main(String[] args) {
        int totalSeconds = getTotalSeconds("10:10:10");
        System.out.println("Github Seconds = " + totalSeconds);
    }

    public static int getTotalSeconds(String time) {
        int hours = getTotalHours(time);
        int minutes = getTotalMinutes(time);
        int seconds = getSeconds(time);

        return hours * 3600 + minutes * 60 + seconds;
    }

    public static int getSeconds(String time) {
        return Integer.parseInt(time.substring(6, 8));
    }

    public static int getTotalMinutes(String time) {
        if (time.length() > 8) {
            throw new NumberFormatException("your time was too long!");
        }

        return Integer.parseInt(time.substring(3, 5));
    }

    public static int getTotalHours(String time) {
        return Integer.parseInt(time.substring(0, 2));
    }

    public static int getMilliseconds(String time) {
        if (time.length() > 11) {
            throw new NumberFormatException("your time was too long!");
        }

        return Integer.parseInt(time.substring(9, 11));
    }
}