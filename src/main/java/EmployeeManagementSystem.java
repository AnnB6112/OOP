import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.io.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Vector;

public class EmployeeManagementSystem extends JFrame {
    private JTable employeeTable;
    private DefaultTableModel tableModel;
    private List<Employee> employees;
    private static final String CSV_FILE = "motorph_employee_data.csv";

    private JButton viewButton;
    private JButton updateButton;
    private JButton deleteButton;
    private JButton newButton;

    public EmployeeManagementSystem() {
        super("Employee Management System");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(800, 600);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        employees = new ArrayList<>();

        initializeTable();
        loadEmployees();    // Load from current working directory
        initializeUI();

        SwingUtilities.invokeLater(() -> {
            validate();
            repaint();
        });
    }

    private void initializeTable() {
        String[] columnNames = {
                "Employee Number", "Last Name", "First Name", "SSS Number",
                "PhilHealth Number", "TIN", "Pag-IBIG Number"
        };
        tableModel = new DefaultTableModel(columnNames, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        employeeTable = new JTable(tableModel);
        employeeTable.setFillsViewportHeight(true);
        employeeTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
    }

    private void initializeUI() {
        JScrollPane scrollPane = new JScrollPane(employeeTable);
        add(scrollPane, BorderLayout.CENTER);

        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        viewButton = new JButton("View");
        updateButton = new JButton("Update");
        deleteButton = new JButton("Delete");
        newButton = new JButton("New");

        viewButton.setEnabled(false);
        updateButton.setEnabled(false);
        deleteButton.setEnabled(false);

        buttonPanel.add(viewButton);
        buttonPanel.add(updateButton);
        buttonPanel.add(deleteButton);
        buttonPanel.add(newButton);

        add(buttonPanel, BorderLayout.SOUTH);

        viewButton.addActionListener(e -> viewEmployee());
        updateButton.addActionListener(e -> updateEmployee());
        deleteButton.addActionListener(e -> deleteEmployee());
        newButton.addActionListener(e -> new NewEmployeeFrame(this));

        employeeTable.getSelectionModel().addListSelectionListener(e -> {
            boolean selected = employeeTable.getSelectedRow() != -1;
            viewButton.setEnabled(selected);
            updateButton.setEnabled(selected);
            deleteButton.setEnabled(selected);
        });
    }

    private void loadEmployees() {
        employees.clear(); // Clear list to avoid duplicates

        File file = new File(CSV_FILE);
        if (!file.exists()) {
            showError("CSV file not found: " + CSV_FILE);
            return;
        }

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            boolean isFirstLine = true;

            while ((line = reader.readLine()) != null) {
                line = line.replace("\uFEFF", "").trim();
                if (line.isEmpty()) continue;
                if (isFirstLine) {
                    isFirstLine = false;
                    continue; // Skip header
                }

                try {
                    Employee emp = Employee.fromCSV(line);
                    employees.add(emp);
                    addEmployeeToTable(emp);
                } catch (Exception ex) {
                    System.err.println("Invalid CSV line: " + line);
                    ex.printStackTrace();
                }
            }
        } catch (IOException e) {
            showError("Error loading employees: " + e.getMessage());
        }
    }

    private void addEmployeeToTable(Employee emp) {
        Vector<String> row = new Vector<>();
        row.add(emp.getEmployeeNumber());
        row.add(emp.getLastName());
        row.add(emp.getFirstName());
        row.add(emp.getSssNumber());
        row.add(emp.getPhilHealthNumber());
        row.add(emp.getTinNumber());
        row.add(emp.getPagIbigNumber());
        tableModel.addRow(row);
    }

    public void addEmployee(Employee emp) {
        employees.add(emp);
        addEmployeeToTable(emp);
        saveEmployees();
    }

    public void updateEmployeeInList(Employee updatedEmp, int index) {
        employees.set(index, updatedEmp);
        refreshTable();
        saveEmployees();
    }

    public void deleteEmployee() {
        int selectedRow = employeeTable.getSelectedRow();
        if (selectedRow != -1) {
            int confirm = JOptionPane.showConfirmDialog(this,
                    "Are you sure you want to delete this employee?",
                    "Confirm Delete",
                    JOptionPane.YES_NO_OPTION);

            if (confirm == JOptionPane.YES_OPTION) {
                employees.remove(selectedRow);
                refreshTable();
                saveEmployees();
            }
        }
    }

    private void refreshTable() {
        tableModel.setRowCount(0);
        for (Employee emp : employees) {
            addEmployeeToTable(emp);
        }
    }

    private void saveEmployees() {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(CSV_FILE))) {
            writer.write(Employee.getCSVHeader());
            writer.newLine();
            for (Employee emp : employees) {
                writer.write(emp.toCSV());
                writer.newLine();
            }
            writer.flush();
            System.out.println("CSV file saved: " + CSV_FILE);
        } catch (IOException e) {
            showError("Error saving employees: " + e.getMessage());
        }
    }

    private void viewEmployee() {
        int row = employeeTable.getSelectedRow();
        if (row != -1) {
            new EmployeeDetailsFrame(employees.get(row));
        }
    }

    private void updateEmployee() {
        int row = employeeTable.getSelectedRow();
        if (row != -1) {
            new UpdateEmployeeFrame(this, employees.get(row), row);
        }
    }

    private void showError(String message) {
        JOptionPane.showMessageDialog(this, message, "Error", JOptionPane.ERROR_MESSAGE);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            EmployeeManagementSystem app = new EmployeeManagementSystem();
            app.setVisible(true);
        });
    }
}
