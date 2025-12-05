package dao;

import model.Account;

public interface AccountDao {

    boolean addAccount(Account account);
    Account getAcconut(int acc_no);
    boolean updateAccountBalance(int acc_no, double amount, boolean isCredit);
    boolean deleteAccount(int acc_no);
}
