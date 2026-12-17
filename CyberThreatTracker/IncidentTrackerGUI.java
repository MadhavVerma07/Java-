import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.List;

public class IncidentTrackerGUI extends JFrame {
    private JTextField txtId, txtTitle, txtAsset, txtSearch;
    private JComboBox<String> cmbCategory, cmbSeverity, cmbStatus;
    private JButton btnAdd, btnUpdate, btnDelete, btnClear, btnSearch, btnShowAll;
    private JTable table;
    private DefaultTableModel tableModel;
    private DatabaseManager dbManager;

    public IncidentTrackerGUI() {
        dbManager = new DatabaseManager();
        setTitle("Cyber Threat & Incident Management System (SQLite)");
        setSize(920, 580);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        // 1. TOP PANEL: Search Bar
        JPanel searchPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 10));
        searchPanel.setBorder(BorderFactory.createTitledBorder("Search SQLite Records"));
        txtSearch = new JTextField(25);
        btnSearch = new JButton("Search");
        btnShowAll = new JButton("Show All");
        searchPanel.add(new JLabel("Keyword (Title/Asset/Category):"));
        searchPanel.add(txtSearch);
        searchPanel.add(btnSearch);
        searchPanel.add(btnShowAll);
        add(searchPanel, BorderLayout.NORTH);

        // 2. LEFT PANEL: Input Form
        JPanel formPanel = new JPanel(new GridLayout(7, 2, 8, 12));
        formPanel.setBorder(BorderFactory.createTitledBorder("Incident Details"));
        formPanel.setPreferredSize(new Dimension(340, 0));

        txtId = new JTextField();
        txtId.setEditable(false);
        txtTitle = new JTextField();
        cmbCategory = new JComboBox<>(new String[]{"Phishing", "Malware", "DDoS", "SQL Injection", "Unauthorized Access"});
        cmbSeverity = new JComboBox<>(new String[]{"Low", "Medium", "High", "Critical"});
        txtAsset = new JTextField();
        cmbStatus = new JComboBox<>(new String[]{"Open", "Investigating", "Resolved"});

        formPanel.add(new JLabel("Incident ID (Auto):")); formPanel.add(txtId);
        formPanel.add(new JLabel("Incident Title:*")); formPanel.add(txtTitle);
        formPanel.add(new JLabel("Attack Category:")); formPanel.add(cmbCategory);
        formPanel.add(new JLabel("Severity Level:")); formPanel.add(cmbSeverity);
        formPanel.add(new JLabel("Affected Asset:*")); formPanel.add(txtAsset);
        formPanel.add(new JLabel("Current Status:")); formPanel.add(cmbStatus);

        add(formPanel, BorderLayout.WEST);

        // 3. CENTER PANEL: JTable
        String[] columns = {"ID", "Title", "Category", "Severity", "Affected Asset", "Status"};
        tableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) { return false; }
        };
        table = new JTable(tableModel);
        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setBorder(BorderFactory.createTitledBorder("SQLite Incident Database Records (security_tracker.db)"));
        add(scrollPane, BorderLayout.CENTER);

        // 4. BOTTOM PANEL: Action Buttons
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 10));
        btnAdd = new JButton("Insert Record");
        btnUpdate = new JButton("Update Selected");
        btnDelete = new JButton("Delete Selected");
        btnClear = new JButton("Clear Form");

        buttonPanel.add(btnAdd);
        buttonPanel.add(btnUpdate);
        buttonPanel.add(btnDelete);
        buttonPanel.add(btnClear);
        add(buttonPanel, BorderLayout.SOUTH);

        // Load initial data from SQLite
        loadTableData("");

        // EVENT LISTENERS
        btnAdd.addActionListener(e -> insertRecord());
        btnUpdate.addActionListener(e -> updateRecord());
        btnDelete.addActionListener(e -> deleteRecord());
        btnClear.addActionListener(e -> clearForm());
        btnSearch.addActionListener(e -> loadTableData(txtSearch.getText().trim()));
        btnShowAll.addActionListener(e -> {
            txtSearch.setText("");
            loadTableData("");
        });

        table.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                int row = table.getSelectedRow();
                if (row != -1) {
                    txtId.setText(tableModel.getValueAt(row, 0).toString());
                    txtTitle.setText(tableModel.getValueAt(row, 1).toString());
                    cmbCategory.setSelectedItem(tableModel.getValueAt(row, 2).toString());
                    cmbSeverity.setSelectedItem(tableModel.getValueAt(row, 3).toString());
                    txtAsset.setText(tableModel.getValueAt(row, 4).toString());
                    cmbStatus.setSelectedItem(tableModel.getValueAt(row, 5).toString());
                }
            }
        });
    }

    private boolean validateInput() {
        if (txtTitle.getText().trim().isEmpty() || txtAsset.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Title and Affected Asset cannot be empty!", "Validation Error", JOptionPane.WARNING_MESSAGE);
            return false;
        }
        return true;
    }

    private void insertRecord() {
        if (!validateInput()) return;
        Incident inc = new Incident(0, txtTitle.getText().trim(), cmbCategory.getSelectedItem().toString(),
                cmbSeverity.getSelectedItem().toString(), txtAsset.getText().trim(), cmbStatus.getSelectedItem().toString());
        if (dbManager.insertIncident(inc)) {
            JOptionPane.showMessageDialog(this, "Incident saved to SQLite database!");
            clearForm();
            loadTableData("");
        }
    }

    private void updateRecord() {
        if (txtId.getText().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please select a record from the table to update.", "Selection Error", JOptionPane.WARNING_MESSAGE);
            return;
        }
        if (!validateInput()) return;
        int id = Integer.parseInt(txtId.getText());
        Incident inc = new Incident(id, txtTitle.getText().trim(), cmbCategory.getSelectedItem().toString(),
                cmbSeverity.getSelectedItem().toString(), txtAsset.getText().trim(), cmbStatus.getSelectedItem().toString());
        if (dbManager.updateIncident(inc)) {
            JOptionPane.showMessageDialog(this, "Incident updated in SQLite database!");
            clearForm();
            loadTableData("");
        }
    }

    private void deleteRecord() {
        if (txtId.getText().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please select a record from the table to delete.", "Selection Error", JOptionPane.WARNING_MESSAGE);
            return;
        }
        int confirm = JOptionPane.showConfirmDialog(this, "Are you sure you want to delete this record?", "Confirm Delete", JOptionPane.YES_NO_OPTION);
        if (confirm == JOptionPane.YES_OPTION) {
            int id = Integer.parseInt(txtId.getText());
            if (dbManager.deleteIncident(id)) {
                JOptionPane.showMessageDialog(this, "Incident deleted from SQLite database!");
                clearForm();
                loadTableData("");
            }
        }
    }

    private void loadTableData(String keyword) {
        tableModel.setRowCount(0);
        List<Incident> list = dbManager.getIncidents(keyword);
        for (Incident inc : list) {
            tableModel.addRow(new Object[]{
                inc.getId(), inc.getTitle(), inc.getCategoryName(),
                inc.getSeverity(), inc.getAffectedAsset(), inc.getStatus()
            });
        }
    }

    private void clearForm() {
        txtId.setText("");
        txtTitle.setText("");
        txtAsset.setText("");
        cmbCategory.setSelectedIndex(0);
        cmbSeverity.setSelectedIndex(0);
        cmbStatus.setSelectedIndex(0);
        table.clearSelection();
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new IncidentTrackerGUI().setVisible(true));
    }
}
