package com.supermarket.ui;

import java.awt.*;
import java.time.LocalDate;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.border.TitledBorder;
import javax.swing.table.DefaultTableModel;
import logic.*;

public class CreditDashboardUI extends JFrame {

    private CreditManager manager;
    private CreditAccount activeAccount;

    // Zone 1: Top Search Bar
    private JTextField txtSearchNationalId = new JTextField(15);
    private JButton btnSearch = new JButton("Search");
    private JButton btnNewCustomer = new JButton("New Customer");
    private JButton btnLogout = new JButton("Logout");

    // Zone 2: Customer Balance Card
    private JLabel lblName = new JLabel("---");
    private JLabel lblLimit = new JLabel("---");
    private JLabel lblDebt = new JLabel("---");
    private JLabel lblAvailable = new JLabel("---");

    // Zone 3: Tabs & History Table
    private JTextField txtItems = new JTextField(15);
    private JTextField txtSaleAmount = new JTextField(10);
    private JButton btnConfirmSale = new JButton("Add To Debt");

    private JTextField txtPayAmount = new JTextField(10);
    private JComboBox<String> cmbPayMethod = new JComboBox<>(new String[]{"Cash", "M-Pesa", "Card"});
    private JTextField txtRefCode = new JTextField(10);
    private JButton btnConfirmPayment = new JButton("Record Payment");

    private JTable tblHistory;

    // Constructor 1: Default standalone constructor
    public CreditDashboardUI() {
        this(new CreditManager(), null);
    }

    // Constructor 2: Full constructor accepting the shared CreditManager and logged-in CreditAccount
    public CreditDashboardUI(CreditManager sharedManager, CreditAccount loggedInAccount) {
        this.manager = (sharedManager != null) ? sharedManager : new CreditManager();
        this.activeAccount = loggedInAccount;

        // Pull logged-in user's name for the window title if available
        if (this.activeAccount != null) {
            String fullName = this.activeAccount.getCustomer().getFullName();
            setTitle("Supermarket Credit Management System - Logged in as: " + fullName);
            txtSearchNationalId.setText(this.activeAccount.getCustomer().getNationalId());
        } else {
            setTitle("Supermarket Credit Management System");
        }

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(860, 560);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));
        ((JPanel) getContentPane()).setBorder(new EmptyBorder(10, 10, 10, 10));

        // --- ZONE 1: TOP SEARCH BAR ---
        JPanel topPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 5));
        topPanel.setBorder(new TitledBorder("Customer Lookup"));
        topPanel.add(btnNewCustomer);
        topPanel.add(new JLabel("National ID:"));
        topPanel.add(txtSearchNationalId);
        topPanel.add(btnSearch);
        topPanel.add(btnLogout);
        add(topPanel, BorderLayout.NORTH);

        // --- CENTER WRAPPER (ZONE 2 + ZONE 3) ---
        JPanel centerWrapper = new JPanel(new BorderLayout(10, 10));

        // ZONE 2: CUSTOMER BALANCE CARD
        JPanel balancePanel = new JPanel(new GridLayout(2, 4, 10, 5));
        balancePanel.setBorder(new TitledBorder("Customer Balance Summary"));
        Font headerFont = new Font("Segoe UI", Font.PLAIN, 13);
        Font valueFont = new Font("Segoe UI", Font.BOLD, 16);

        JLabel[] headers = {
            new JLabel("Customer Name"),
            new JLabel("Credit Limit"),
            new JLabel("Current Debt"),
            new JLabel("Available Credit")
        };
        for (JLabel h : headers) {
            h.setFont(headerFont);
            balancePanel.add(h);
        }

        JLabel[] values = {lblName, lblLimit, lblDebt, lblAvailable};
        for (JLabel v : values) {
            v.setFont(valueFont);
            balancePanel.add(v);
        }
        centerWrapper.add(balancePanel, BorderLayout.NORTH);

        // ZONE 3: BOTTOM WORKSPACE (TABS LEFT + TABLE RIGHT)
        JSplitPane splitPane = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT);
        splitPane.setDividerLocation(310);
        splitPane.setResizeWeight(0.36);

        // Left: Tabbed Pane
        JTabbedPane tabbedPane = new JTabbedPane();

        // Tab 1: Credit Sale
        JPanel salePanel = new JPanel(new GridBagLayout());
        salePanel.setBorder(new EmptyBorder(10, 10, 10, 10));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(6, 6, 6, 6);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        gbc.gridx = 0; gbc.gridy = 0; salePanel.add(new JLabel("Items:"), gbc);
        gbc.gridx = 1; gbc.gridy = 0; salePanel.add(txtItems, gbc);
        gbc.gridx = 0; gbc.gridy = 1; salePanel.add(new JLabel("Sale Amount:"), gbc);
        gbc.gridx = 1; gbc.gridy = 1; salePanel.add(txtSaleAmount, gbc);
        gbc.gridx = 0; gbc.gridy = 2; gbc.gridwidth = 2; salePanel.add(btnConfirmSale, gbc);
        tabbedPane.addTab("Credit Sale", salePanel);

        // Tab 2: Repayment
        JPanel payPanel = new JPanel(new GridBagLayout());
        payPanel.setBorder(new EmptyBorder(10, 10, 10, 10));
        GridBagConstraints gbc2 = new GridBagConstraints();
        gbc2.insets = new Insets(6, 6, 6, 6);
        gbc2.fill = GridBagConstraints.HORIZONTAL;

        gbc2.gridx = 0; gbc2.gridy = 0; payPanel.add(new JLabel("Amount:"), gbc2);
        gbc2.gridx = 1; gbc2.gridy = 0; payPanel.add(txtPayAmount, gbc2);
        gbc2.gridx = 0; gbc2.gridy = 1; payPanel.add(new JLabel("Method:"), gbc2);
        gbc2.gridx = 1; gbc2.gridy = 1; payPanel.add(cmbPayMethod, gbc2);
        gbc2.gridx = 0; gbc2.gridy = 2; payPanel.add(new JLabel("Ref Code:"), gbc2);
        gbc2.gridx = 1; gbc2.gridy = 2; payPanel.add(txtRefCode, gbc2);
        gbc2.gridx = 0; gbc2.gridy = 3; gbc2.gridwidth = 2; payPanel.add(btnConfirmPayment, gbc2);
        tabbedPane.addTab("Repayment", payPanel);

        splitPane.setLeftComponent(tabbedPane);

        // Right: Non-Editable Transaction Table
        String[] columns = {"Date", "Type", "Details", "Amount", "Balance After"};
        DefaultTableModel tableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        tblHistory = new JTable(tableModel);
        JScrollPane tableScroll = new JScrollPane(tblHistory);
        tableScroll.setBorder(new TitledBorder("Transaction History"));
        splitPane.setRightComponent(tableScroll);

        centerWrapper.add(splitPane, BorderLayout.CENTER);
        add(centerWrapper, BorderLayout.CENTER);

        // --- WIRE BUTTON ACTIONS ---
        btnNewCustomer.addActionListener(e -> handleNewCustomer());
        btnSearch.addActionListener(e -> handleSearch());
        txtSearchNationalId.addActionListener(e -> handleSearch());
        btnLogout.addActionListener(e -> handleLogout());
        btnConfirmSale.addActionListener(e -> handleCreditSale());
        btnConfirmPayment.addActionListener(e -> handleRepayment());

        refreshScreen();
    }

    private void refreshScreen() {
        DefaultTableModel model = (DefaultTableModel) tblHistory.getModel();
        model.setRowCount(0);

        if (activeAccount == null) {
            lblName.setText("---");
            lblLimit.setText("---");
            lblDebt.setText("---");
            lblAvailable.setText("---");
            btnConfirmSale.setEnabled(false);
            btnConfirmPayment.setEnabled(false);
        } else {
            lblName.setText(activeAccount.getCustomer().getFullName());
            lblLimit.setText(String.format("KES %,.2f", activeAccount.getCreditLimit()));
            lblDebt.setText(String.format("KES %,.2f", activeAccount.getCurrentDebt()));
            lblAvailable.setText(String.format("KES %,.2f", activeAccount.getAvailableCredit()));

            btnConfirmSale.setEnabled(true);
            btnConfirmPayment.setEnabled(true);

            for (CreditTransaction tx : activeAccount.getHistory()) {
                model.addRow(new Object[]{
                    tx.getDate(),
                    tx.getType(),
                    tx.getDetails(),
                    String.format("%,.2f", tx.getAmount()),
                    String.format("%,.2f", tx.getBalanceAfter())
                });
            }
        }
    }

    private void handleNewCustomer() {
        String name = JOptionPane.showInputDialog(this, "Enter Full Name:");
        if (name == null || name.trim().isEmpty()) return;

        String nationalId = JOptionPane.showInputDialog(this, "Enter National ID:");
        if (nationalId == null || nationalId.trim().isEmpty()) return;

        if (manager.findByNationalId(nationalId.trim()) != null) {
            JOptionPane.showMessageDialog(this, "A customer with this National ID already exists.");
            return;
        }

        String limitStr = JOptionPane.showInputDialog(this, "Enter Credit Limit:");
        if (limitStr == null || limitStr.trim().isEmpty()) return;

        try {
            double limit = Double.parseDouble(limitStr.trim());
            if (limit <= 0) {
                JOptionPane.showMessageDialog(this, "Credit limit must be greater than 0.");
                return;
            }

            manager.registerNewAccount(nationalId.trim(), name.trim(), limit);
            activeAccount = manager.findByNationalId(nationalId.trim());
            txtSearchNationalId.setText(nationalId.trim());
            refreshScreen();
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Invalid number.");
        }
    }

    private void handleSearch() {
        String nationalId = txtSearchNationalId.getText().trim();
        if (nationalId.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please enter a National ID.");
            return;
        }

        activeAccount = manager.findByNationalId(nationalId);
        if (activeAccount == null) {
            JOptionPane.showMessageDialog(this, "Customer not found.");
        }
        refreshScreen();
    }

    private void handleLogout() {
        new LoginUI().setVisible(true);
        this.dispose();
    }

    private void handleCreditSale() {
        if (activeAccount == null) return;

        String items = txtItems.getText().trim();
        if (items.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please enter item details.");
            return;
        }

        try {
            double amount = Double.parseDouble(txtSaleAmount.getText().trim());
            if (amount <= 0) {
                JOptionPane.showMessageDialog(this, "Sale amount must be greater than 0.");
                return;
            }

            String date = LocalDate.now().toString();
            boolean ok = manager.recordCreditPurchase(
                activeAccount.getCustomer().getNationalId(), items, amount, date
            );

            if (!ok) {
                JOptionPane.showMessageDialog(this, "Blocked: Exceeds Credit Limit!");
            } else {
                txtItems.setText("");
                txtSaleAmount.setText("");
                refreshScreen();
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Invalid number.");
        }
    }

    private void handleRepayment() {
        if (activeAccount == null) return;

        try {
            double amount = Double.parseDouble(txtPayAmount.getText().trim());
            if (amount <= 0) {
                JOptionPane.showMessageDialog(this, "Payment amount must be greater than 0.");
                return;
            }

            String method = cmbPayMethod.getSelectedItem().toString();
            String ref = txtRefCode.getText().trim();
            if (!method.equals("Cash") && ref.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Reference code is required for " + method + " payments.");
                return;
            }

            String date = LocalDate.now().toString();
            boolean ok = manager.recordCustomerRepayment(
                activeAccount.getCustomer().getNationalId(), amount, method, ref, date
            );

            if (!ok) {
                JOptionPane.showMessageDialog(this, "Blocked: Invalid payment amount!");
            } else {
                txtPayAmount.setText("");
                txtRefCode.setText("");
                refreshScreen();
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Invalid number.");
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new LoginUI().setVisible(true));
    }
}