package service;

import model.Account;

public interface AccountService {
    boolean saveAccount();
    Account findAccount();
    boolean modifyAccountBalance();
    boolean removeAccount();
}
