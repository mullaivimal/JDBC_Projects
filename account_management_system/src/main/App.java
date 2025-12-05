package main;

import java.util.Scanner;

import model.Account;
import service.AccountService;
import service.AccountServiceImple;

public class App {
    private static Scanner sc = new Scanner(System.in); 
    private static AccountService service = new AccountServiceImple();
    public static void main( String[] args )
    {
        while(true){
        System.out.println("1. Add account");
        System.out.println("2. Find account");
        System.out.println("3. Update account balance");
        System.out.println("4. Delete account");
        System.out.println("5. Exit");
        System.out.print("Enter the Option : ");
        int option = sc.nextInt();
        switch (option) {
            case 1:
                System.out.println(service.saveAccount()?"Added" : "Error");
                break;
            case 2:
                Account account = service.findAccount();
                if(account!=null)
                    System.out.println(account);
                break;
            case 3:
                System.out.println(service.modifyAccountBalance()?"Updated":"Error");
                break;
            case 4:
                if(service.removeAccount())
                    System.out.println("Removed");
                break;
            case 5:
                System.exit(0);            
            default: 
            System.out.println("Invalid");
        }
    }
}
}
