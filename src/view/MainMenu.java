package view;
import javax.swing.*;
import model.Account;
import model.Transaction;
import java.sql.*;

public class MainMenu extends JFrame {
    JButton addBtn, viewBtn, depositBtn, withdrawBtn;
    JTextArea output;

    public MainMenu() {
        setTitle("Banking System");
        setSize(500, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(null);

        addBtn = new JButton("Add Account");
        viewBtn = new JButton("View Accounts");
        depositBtn = new JButton("Deposit");
        withdrawBtn = new JButton("Withdraw");
        output = new JTextArea();

        addBtn.setBounds(30, 30, 150, 30);
        viewBtn.setBounds(200, 30, 150, 30);
        depositBtn.setBounds(30, 80, 150, 30);
        withdrawBtn.setBounds(200, 80, 150, 30);
        output.setBounds(30, 130, 400, 200);

        add(addBtn); add(viewBtn); add(depositBtn); add(withdrawBtn); add(output);

        addBtn.addActionListener(e -> {
            String name = JOptionPane.showInputDialog("Enter name:");
            double bal = Double.parseDouble(JOptionPane.showInputDialog("Enter initial balance:"));
            Account.addAccount(name, bal);
            JOptionPane.showMessageDialog(this, "Account added successfully!");
        });

        viewBtn.addActionListener(e -> {
            output.setText("");
            try {
                ResultSet rs = Account.getAllAccounts();
                while (rs.next()) {
                    output.append(rs.getInt("account_no") + " - " + rs.getString("name") + " - " + rs.getDouble("balance") + "\n");
                }
            } catch (SQLException ex) { ex.printStackTrace(); }
        });

        depositBtn.addActionListener(e -> {
            int acc = Integer.parseInt(JOptionPane.showInputDialog("Account No:"));
            double amt = Double.parseDouble(JOptionPane.showInputDialog("Deposit Amount:"));
            Transaction.performTransaction(acc, "deposit", amt);
            JOptionPane.showMessageDialog(this, "Deposit successful!");
        });

        withdrawBtn.addActionListener(e -> {
            int acc = Integer.parseInt(JOptionPane.showInputDialog("Account No:"));
            double amt = Double.parseDouble(JOptionPane.showInputDialog("Withdraw Amount:"));
            Transaction.performTransaction(acc, "withdraw", amt);
            JOptionPane.showMessageDialog(this, "Withdraw successful!");
        });
    }

    public static void main(String[] args) {
        new MainMenu().setVisible(true);
    }
}
