package util;

import java.util.Scanner;

public class InputUtil {
    private static final Scanner scanner = new Scanner(System.in);

    public static String nextLine(String msg) {
        System.out.print(msg);
        return scanner.nextLine();
    }

    public static double nextDouble(String msg) {
        System.out.print(msg);
        return Double.parseDouble(scanner.nextLine());
    }
}