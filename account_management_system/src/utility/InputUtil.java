package utility;

import java.util.Scanner;

public class InputUtil {
     private static Scanner sc = new Scanner(System.in);

    public static int getInt(String message){
        System.out.print(message);
        while(!sc.hasNextInt()){
            System.out.println("Invalid");
            sc.next();
            System.out.print(message);
        }
        return sc.nextInt();
    }

    public static String getString(String message){
        System.out.print(message);
        sc.nextLine();
        String temp = sc.nextLine();
        while(temp.trim().isEmpty()){
            System.out.println("Invalid");
            System.out.print(message);
            temp = sc.nextLine();
        }
        return temp;
    }

    public static double getDouble(String message) {
    System.out.print(message);
    while (!sc.hasNextDouble()) {
        System.out.println("Invalid");
        sc.next();
        System.out.print(message);
    }
    return sc.nextDouble();
}
}
