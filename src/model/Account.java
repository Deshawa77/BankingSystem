/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;
import java.sql.*;

public class Account {
    private int accountNo;
    private String name;
    private double balance;

    public Account(int accountNo, String name, double balance) {
        this.accountNo = accountNo;
        this.name = name;
        this.balance = balance;
    }

    public Account(String name, double balance) {
        this.name = name;
        this.balance = balance;
    }

    public int getAccountNo() { return accountNo; }
    public String getName() { return name; }
    public double getBalance() { return balance; }

    public static void addAccount(String name, double balance) {
        try {
            Connection con = DatabaseConnection.getConnection();
            PreparedStatement ps = con.prepareStatement("INSERT INTO accounts(name,balance) VALUES (?,?)");
            ps.setString(1, name);
            ps.setDouble(2, balance);
            ps.executeUpdate();
            System.out.println("Account added!");
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public static ResultSet getAllAccounts() {
        try {
            Connection con = DatabaseConnection.getConnection();
            Statement st = con.createStatement();
            return st.executeQuery("SELECT * FROM accounts");
        } catch (SQLException e) {
            e.printStackTrace();
            return null;
        }
    }
}
