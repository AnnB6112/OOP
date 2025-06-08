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
    private static final String CSV_FILE = "employees.csv";
    private JButton viewButton;
    private JButton updateButton;
    private JButton deleteButton;
    private JButton newButton;

    public EmployeeManagementSystem() {
        setTitle("Employee Management System");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(800, 600);
        setLocationRelativeTo(null);

        // Initialize components
        employees = new ArrayList<>();
        initializeTable();
        loadEmployees();

        // Create buttons panel
        JPanel buttonPanel = new JPanel();
        viewButton = new JButton("View Employee");
        updateButton = new JButton("Update Employee");
        deleteButton = new JButton("Delete Employee");
        newButton = new JButton("New Employee");
        
        // Initially disable buttons that require selection
        viewButton.setEnabled(false);
        updateButton.setEnabled(false);
        deleteButton.setEnabled(false);

        buttonPanel.add(viewButton);
        buttonPanel.add(updateButton);
        buttonPanel.add(deleteButton);
        buttonPanel.add(newButton);

        // Add components to frame
        setLayout(new BorderLayout());
        add(new JScrollPane(employeeTable), BorderLayout.CENTER);
        add(buttonPanel, BorderLayout.SOUTH);

        // Add button listeners
        viewButton.addActionListener(e -> viewEmployee());
        updateButton.addActionListener(e -> updateEmployee());
        deleteButton.addActionListener(e -> deleteEmployee());
        newButton.addActionListener(e -> new NewEmployeeFrame(this));

        // Add table selection listener
        employeeTable.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                boolean hasSelection = employeeTable.getSelectedRow() != -1;
                viewButton.setEnabled(hasSelection);
                updateButton.setEnabled(hasSelection);
                deleteButton.setEnabled(hasSelection);
            }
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
        employeeTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
    }

    private void loadEmployees() {
        try {
            File file = new File(CSV_FILE);
            if (!file.exists()) {
                file.createNewFile();
                return;
            }

            BufferedReader reader = new BufferedReader(new FileReader(file));
            String line;
            while ((line = reader.readLine()) != null) {
                Employee employee = Employee.fromCSV(line);
                employees.add(employee);
                addEmployeeToTable(employee);
            }
            reader.close();
        } catch (IOException e) {
            JOptionPane.showMessageDialog(this, "Error loading employees: " + e.getMessage(),
                "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void addEmployeeToTable(Employee employee) {
        Vector<String> row = new Vector<>();
        row.add(employee.getEmployeeNumber());
        row.add(employee.getLastName());
        row.add(employee.getFirstName());
        row.add(employee.getSssNumber());
        row.add(employee.getPhilHealthNumber());
        row.add(employee.getTinNumber());
        row.add(employee.getPagIbigNumber());
        tableModel.addRow(row);
    }

    public void addEmployee(Employee employee) {
        employees.add(employee);
        addEmployeeToTable(employee);
        saveEmployees();
    }

    public void updateEmployeeInList(Employee updatedEmployee, int index) {
        employees.set(index, updatedEmployee);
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
        for (Employee employee : employees) {
            addEmployeeToTable(employee);
        }
    }

    private void saveEmployees() {
        try {
            BufferedWriter writer = new BufferedWriter(new FileWriter(CSV_FILE));
            for (Employee employee : employees) {
                writer.write(employee.toCSV());
                writer.newLine();
            }
            writer.close();
        } catch (IOException e) {
            JOptionPane.showMessageDialog(this, "Error saving employees: " + e.getMessage(),
                "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void viewEmployee() {
        int selectedRow = employeeTable.getSelectedRow();
        if (selectedRow != -1) {
            Employee selectedEmployee = employees.get(selectedRow);
            new EmployeeDetailsFrame(selectedEmployee);
        }
    }

    private void updateEmployee() {
        int selectedRow = employeeTable.getSelectedRow();
        if (selectedRow != -1) {
            Employee selectedEmployee = employees.get(selectedRow);
            new UpdateEmployeeFrame(this, selectedEmployee, selectedRow);
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new EmployeeManagementSystem().setVisible(true);
        });
    }
} 