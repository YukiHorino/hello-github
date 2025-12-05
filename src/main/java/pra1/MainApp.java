package pra1;
    	import java.time.Duration;
import java.time.LocalTime;

    	public class MainApp {
    	    public static void main(String[] args) {
    	        InputReader inputReader = new InputReader();
    	        TimeProvider provider = new TimeProvider();
    	        TimeCalculator calculator = new TimeCalculator();
    	        ShowCurrentTime disp = new ShowCurrentTime();

    	        LocalTime endTime = inputReader.readEndTime();
    	        LocalTime now = provider.getNow();
    	        Duration diff = calculator.calTime(now, endTime);

    	        disp.disp(now);
    	        disp.showRemaining(diff);
    	    }
    	}
