package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Savepoint;
import java.sql.Statement;

import exception.AccountNotFoundException;
import model.Account;
import utility.DBConnection;

public class AccountDaoImple implements AccountDao{

    @Override
    public boolean addAccount(Account account) {
         String query = "insert into account values(?,?,?)";
        try (Connection connection = DBConnection.getConnection()) {
            PreparedStatement statement = connection.prepareStatement(query);
            statement.setInt(1, account.getAcc_no());
            statement.setString(2, account.getName());
            statement.setDouble(3, account.getBalance());
            return statement.executeUpdate()>0;
        } catch (Exception e) {
           e.printStackTrace();
        }
        return false;
    }

    @Override
    public Account getAcconut(int acc_no) {
       String query = "select * from account where acc_no = ?";
       Account account = null;
       try (Connection connection = DBConnection.getConnection()) {
           PreparedStatement statement = connection.prepareStatement(query);
            statement.setInt(1, acc_no);
            ResultSet rs = statement.executeQuery();
            if(rs.next())
                account= new Account(rs.getInt(1), rs.getString(2), rs.getDouble(3));   
            else
                throw new AccountNotFoundException("Account with number "+acc_no+" is not found");
       } catch (Exception e) {
        e.printStackTrace();
       }
       return account;
    }

    @Override
    public boolean deleteAccount(int acc_no) {
        String query = "delete from account where acc_no=?";
        Account account = getAcconut(acc_no);
       if(account != null){
        try (Connection connection = DBConnection.getConnection()) {
        PreparedStatement statement = connection.prepareStatement(query);
        statement.setInt(1, acc_no);
        return statement.executeUpdate()>0;
       } catch (Exception e) {
         e.printStackTrace();
       }
       }
       return false;
    }

    @Override
    public boolean updateAccountBalance(int acc_no, double amount, boolean isCredit) {
        String getBalance = "select balance from account where acc_no = ?";
        String inserTransaction = "insert into transaction_history (acc_no, amount, type, status) values(?,?,?,?)";
        String updateQuery = "update account set balance = ? where acc_no = ?";
        Connection connection = null;
        try  {
            connection = DBConnection.getConnection();
            connection.setAutoCommit(false);// transaction began
            // insert transaction history
            PreparedStatement statement1 = connection.prepareStatement(inserTransaction, Statement.RETURN_GENERATED_KEYS);
            statement1.setInt(1, acc_no);
            statement1.setDouble(2, amount);
            statement1.setString(3, isCredit?"CRIDIT":"DEBIT");
            statement1.setString(4, "Faild");
            statement1.execute();

            ResultSet rs1 = statement1.getGeneratedKeys();
            int txn_id = 0; 
            if(rs1.next()) txn_id = rs1.getInt(1);

            Savepoint sp1 = connection.setSavepoint();
            PreparedStatement statement2 = connection.prepareStatement(getBalance);
            statement2.setInt(1, acc_no);
            ResultSet rs = statement2.executeQuery();
            if(!rs.next()){
                connection.rollback();
                return false;
            }
            double balance = rs.getDouble(1);
            double updatedBalance = isCredit ? balance+amount : balance-amount;
            if(updatedBalance<0){
                connection.rollback(sp1);
                connection.commit();
                return false;
            }
             PreparedStatement statement3 = connection.prepareStatement(updateQuery);
             statement3.setDouble(1, updatedBalance);
             statement3.setInt(2, acc_no);
             boolean updated = statement3.executeUpdate() > 0;
             if(updated){
                String query = "update transaction_history set status = 'Success' where txn_id = ?";
                PreparedStatement statement4 = connection.prepareStatement(query);
                statement4.setInt(1, txn_id);
                statement4.execute();
                connection.commit();
             }
            else{
                connection.rollback(sp1);
                connection.commit();
            }
            return updated;

        } catch (Exception e) {
            e.printStackTrace();
            try {
                if(connection!=null) connection.rollback();
            } catch (SQLException e1) {
                e1.printStackTrace();
            }
        } finally{
            try {
                if(connection!=null){
                    connection.setAutoCommit(true);
                    connection.close();
                }
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
        return false;
    }

}
