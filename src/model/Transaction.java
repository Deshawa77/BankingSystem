/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;
import java.sql.*;

public class Transaction {
    public static void performTransaction(int accountNo, String type, double amount) {
        try {
            Connection con = DatabaseConnection.getConnection();
            
            // Updates the balance
            PreparedStatement getBal = con.prepareStatement("SELECT balance FROM accounts WHERE account_no=?");
            getBal.setInt(1, accountNo);
            ResultSet rs = getBal.executeQuery();
            if (!rs.next()) {
                System.out.println("Account not found!");
                return;
            }
            double balance = rs.getDouble("balance");
            
            if (type.equalsIgnoreCase("withdraw") && balance < amount) {
                System.out.println("Insufficient balance!");
                return;
            }
            
            double newBal = type.equalsIgnoreCase("deposit") ? balance + amount : balance - amount;
            
            PreparedStatement updateBal = con.prepareStatement("UPDATE accounts SET balance=? WHERE account_no=?");
            updateBal.setDouble(1, newBal);
            updateBal.setInt(2, accountNo);
            updateBal.executeUpdate();
            
            // Records the transactions
            PreparedStatement ps = con.prepareStatement(
                "INSERT INTO transactions(account_no, type, amount) VALUES (?, ?, ?)");
            ps.setInt(1, accountNo);
            ps.setString(2, type);
            ps.setDouble(3, amount);
            ps.executeUpdate();
            
            System.out.println("Transaction successful!");
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
