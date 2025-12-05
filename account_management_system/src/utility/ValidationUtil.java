package utility;

public class ValidationUtil {

    public static boolean isValidAccountNumber(int acc_no){
        return acc_no>0;
    }

    public static boolean isValidOption(int option){
        return option>0 && option==1 || option==2;
    }

    public static boolean isValidName(String name){
        return name.matches("[A-Za-z ]{2,}");
    }

    public static boolean isValidBalance(double balance){
        return balance>=0;
    }
    
     public static boolean isValidAmount(double amount){
        return amount>0;
    }
}
