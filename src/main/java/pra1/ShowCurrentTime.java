package pra1;

import java.time.Duration;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

public class ShowCurrentTime {
    public void disp(LocalTime now) {
    	
        DateTimeFormatter TIME_FORMAT = DateTimeFormatter.ofPattern("HH:mm");
    	
        System.out.println("📌 現在時刻: " + now.format(TIME_FORMAT));
    }

    public void showRemaining(Duration diff) {
        long hours = diff.toHours();
        long minutes = diff.toMinutes()%60;
        System.out.println("📌 残り時間: " + hours + "時間 " + minutes + "分");
    }

    public void showError(String message) {
        System.out.println("⚠ " + message);
    }
}
