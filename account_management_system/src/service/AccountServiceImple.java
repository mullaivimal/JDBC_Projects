package service;

import dao.AccountDao;
import dao.AccountDaoImple;
import model.Account;
import utility.InputUtil;
import utility.ValidationUtil;

public class AccountServiceImple implements AccountService{

    private AccountDao dao = new AccountDaoImple();
    @Override
    public boolean saveAccount() {
        int acc_no = InputUtil.getInt("Enter the Account Number : ");
        while(!ValidationUtil.isValidAccountNumber(acc_no)){
            System.out.println("Invalid");
            acc_no = InputUtil.getInt("Enter the Account Number : ");
        }

        String name = InputUtil.getString("Enter the Name : ");
        while(!ValidationUtil.isValidName(name)){
            System.out.println("Invalid");
            name = InputUtil.getString("Enter the Name : ");
        }

        double balance = InputUtil.getDouble("Enter the Balance : ");
        while(!ValidationUtil.isValidBalance(balance)){
            System.out.println("Invalid");
            balance = InputUtil.getDouble("Enter the Balance : ");
        }
        Account account = new Account(acc_no, name, balance);
        return dao.addAccount(account);
    }

    @Override
    public Account findAccount() {
        int acc_no = InputUtil.getInt("Enter the Account Number : ");
        while(!ValidationUtil.isValidAccountNumber(acc_no)){
            System.out.println("Invalid");
            acc_no = InputUtil.getInt("Enter the Account Number : ");
        }
        return dao.getAcconut(acc_no);
    }

    @Override
    public boolean removeAccount() {
       int acc_no = InputUtil.getInt("Enter the Account Number : ");
        while(!ValidationUtil.isValidAccountNumber(acc_no)){
            System.out.println("Invalid");
            acc_no = InputUtil.getInt("Enter the Account Number : ");
        }
        return dao.deleteAccount(acc_no);
    }

    @Override
    public boolean modifyAccountBalance() {
        int acc_no = InputUtil.getInt("Enter the Account Number : ");
        while(!ValidationUtil.isValidAccountNumber(acc_no)){
            System.out.println("Invalid");
            acc_no = InputUtil.getInt("Enter the Account Number : ");
        }
        System.out.println("1. Credit");
        System.out.println("2. Debit");
        int option = InputUtil.getInt("Enter the option : ");
        while(!ValidationUtil.isValidOption(option)){
            System.out.println("Invalid");
            option = InputUtil.getInt("Enter the option : ");
        }
        boolean isCredit = option==1? true : false;
        double amount = InputUtil.getDouble("Enter the amount : ");
        while(!ValidationUtil.isValidAmount(amount)){
            System.out.println("Invaild");
            amount = InputUtil.getDouble("Enter the amount : ");
        }
        return dao.updateAccountBalance(acc_no, amount, isCredit);
    }
}
