package pra1;

import java.time.LocalTime;
import java.time.format.DateTimeParseException;
import java.util.Scanner;

public class InputReader {
	 private final Scanner scanner = new Scanner(System.in);

	    public LocalTime readEndTime() {
	        while (true) {
	            try {
	                System.out.print("業務終了時間 (例: 18:00): ");
	                return LocalTime.parse(scanner.nextLine());
	            } catch (DateTimeParseException e) {
	                System.out.println("⚠ フォーマットが不正です。再入力してください。");
	            } catch (Exception e) {
	                System.out.println("⚠ 予期せぬエラー: " + e.getMessage());
	            }
	        }
	    }
	}
