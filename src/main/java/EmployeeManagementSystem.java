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
        JButton viewButton = new JButton("View Employee");
        JButton newButton = new JButton("New Employee");
        buttonPanel.add(viewButton);
        buttonPanel.add(newButton);

        // Add components to frame
        setLayout(new BorderLayout());
        add(new JScrollPane(employeeTable), BorderLayout.CENTER);
        add(buttonPanel, BorderLayout.SOUTH);

        // Add button listeners
        viewButton.addActionListener(e -> viewEmployee());
        newButton.addActionListener(e -> new NewEmployeeFrame(this));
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
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Please select an employee to view.",
                "No Selection", JOptionPane.WARNING_MESSAGE);
            return;
        }
        Employee selectedEmployee = employees.get(selectedRow);
        new EmployeeDetailsFrame(selectedEmployee);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new EmployeeManagementSystem().setVisible(true);
        });
    }
} 