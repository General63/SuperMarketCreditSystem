package com.supermarket.ui;

import java.awt.*;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import logic.CreditAccount;
import logic.CreditManager;

public class LoginUI extends JFrame {

    private CreditManager manager = new CreditManager();
    private JTextField txtNationalId = new JTextField(15);
    private JPasswordField txtPassword = new JPasswordField(15);
    private JButton btnLogin = new JButton("Login");
    private JButton btnRegister = new JButton("Register Account");

    public LoginUI() {
        setTitle("Supermarket Credit System - Login");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(400, 240);
        setLocationRelativeTo(null);

        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBorder(new EmptyBorder(15, 20, 15, 20));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8, 8, 8, 8);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        JLabel lblHeader = new JLabel("Customer / Cashier Login", SwingConstants.CENTER);
        lblHeader.setFont(new Font("Segoe UI", Font.BOLD, 16));
        gbc.gridx = 0; gbc.gridy = 0; gbc.gridwidth = 2;
        panel.add(lblHeader, gbc);

        gbc.gridwidth = 1;
        gbc.gridx = 0; gbc.gridy = 1; panel.add(new JLabel("National ID:"), gbc);
        gbc.gridx = 1; gbc.gridy = 1; panel.add(txtNationalId, gbc);

        gbc.gridx = 0; gbc.gridy = 2; panel.add(new JLabel("Password / PIN:"), gbc);
        gbc.gridx = 1; gbc.gridy = 2; panel.add(txtPassword, gbc);

        JPanel btnPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 0));
        btnPanel.add(btnLogin);
        btnPanel.add(btnRegister);
        gbc.gridx = 0; gbc.gridy = 3; gbc.gridwidth = 2;
        panel.add(btnPanel, gbc);

        add(panel);

        btnLogin.addActionListener(e -> handleLogin());
        txtPassword.addActionListener(e -> handleLogin());
        btnRegister.addActionListener(e -> handleQuickRegister());
    }

    private void handleLogin() {
        String nationalId = txtNationalId.getText().trim();
        String password = new String(txtPassword.getPassword()).trim();

        if (nationalId.isEmpty() || password.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Enter both National ID and Password.");
            return;
        }

        // Authenticate and pull the matching account
        CreditAccount account = manager.authenticateUser(nationalId, password);

        if (account != null) {
            String pulledName = account.getCustomer().getFullName();
            JOptionPane.showMessageDialog(this, "Welcome back, " + pulledName + "!");

            // Open the dashboard with the shared manager and logged-in account
            CreditDashboardUI dashboard = new CreditDashboardUI(manager, account);
            dashboard.setVisible(true);
            this.dispose(); // Close the login window
        } else {
            JOptionPane.showMessageDialog(this, "Invalid National ID or Password.", "Login Failed", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void handleQuickRegister() {
        String name = JOptionPane.showInputDialog(this, "Enter Full Name:");
        if (name == null || name.trim().isEmpty()) return;

        String natId = JOptionPane.showInputDialog(this, "Enter National ID:");
        if (natId == null || natId.trim().isEmpty()) return;

        String pass = JOptionPane.showInputDialog(this, "Create Password / PIN:");
        if (pass == null || pass.trim().isEmpty()) return;

        String limitStr = JOptionPane.showInputDialog(this, "Enter Credit Limit:");
        if (limitStr == null || limitStr.trim().isEmpty()) return;

        try {
            double limit = Double.parseDouble(limitStr.trim());
            boolean created = manager.registerNewAccount(natId.trim(), name.trim(), "", pass.trim(), limit);
            if (created) {
                JOptionPane.showMessageDialog(this, "Registered " + name.trim() + "! You can now log in.");
                txtNationalId.setText(natId.trim());
            } else {
                JOptionPane.showMessageDialog(this, "National ID already exists.");
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Invalid credit limit.");
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new LoginUI().setVisible(true));
    }
}