import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class NewEmployeeFrame extends JFrame {
    private EmployeeManagementSystem parentFrame;
    private JTextField employeeNumberField;
    private JTextField lastNameField;
    private JTextField firstNameField;
    private JTextField sssNumberField;
    private JTextField philHealthNumberField;
    private JTextField tinNumberField;
    private JTextField pagIbigNumberField;
    private JTextField basicSalaryField;
    private JTextField positionField;
    private JTextField departmentField;

    public NewEmployeeFrame(EmployeeManagementSystem parent) {
        this.parentFrame = parent;
        setTitle("Add New Employee");
        setSize(400, 600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        initializeComponents();
        setVisible(true);
    }

    private void initializeComponents() {
        setLayout(new BorderLayout());

        // Create form panel
        JPanel formPanel = new JPanel(new GridLayout(0, 2, 10, 5));
        formPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        // Initialize text fields
        employeeNumberField = new JTextField(20);
        lastNameField = new JTextField(20);
        firstNameField = new JTextField(20);
        sssNumberField = new JTextField(20);
        philHealthNumberField = new JTextField(20);
        tinNumberField = new JTextField(20);
        pagIbigNumberField = new JTextField(20);
        basicSalaryField = new JTextField(20);
        positionField = new JTextField(20);
        departmentField = new JTextField(20);

        // Add form fields
        formPanel.add(new JLabel("Employee Number:"));
        formPanel.add(employeeNumberField);
        formPanel.add(new JLabel("Last Name:"));
        formPanel.add(lastNameField);
        formPanel.add(new JLabel("First Name:"));
        formPanel.add(firstNameField);
        formPanel.add(new JLabel("SSS Number:"));
        formPanel.add(sssNumberField);
        formPanel.add(new JLabel("PhilHealth Number:"));
        formPanel.add(philHealthNumberField);
        formPanel.add(new JLabel("TIN:"));
        formPanel.add(tinNumberField);
        formPanel.add(new JLabel("Pag-IBIG Number:"));
        formPanel.add(pagIbigNumberField);
        formPanel.add(new JLabel("Basic Salary:"));
        formPanel.add(basicSalaryField);
        formPanel.add(new JLabel("Position:"));
        formPanel.add(positionField);
        formPanel.add(new JLabel("Department:"));
        formPanel.add(departmentField);

        // Create buttons panel
        JPanel buttonPanel = new JPanel();
        JButton saveButton = new JButton("Save");
        JButton cancelButton = new JButton("Cancel");
        buttonPanel.add(saveButton);
        buttonPanel.add(cancelButton);

        // Add panels to frame
        add(new JScrollPane(formPanel), BorderLayout.CENTER);
        add(buttonPanel, BorderLayout.SOUTH);

        // Add button listeners
        saveButton.addActionListener(e -> saveEmployee());
        cancelButton.addActionListener(e -> dispose());
    }

    private void saveEmployee() {
        // Validate input fields
        if (!validateFields()) {
            return;
        }

        try {
            // Parse basic salary
            double basicSalary = Double.parseDouble(basicSalaryField.getText().trim());

            // Create new employee
            Employee newEmployee = new Employee(
                employeeNumberField.getText().trim(),
                lastNameField.getText().trim(),
                firstNameField.getText().trim(),
                sssNumberField.getText().trim(),
                philHealthNumberField.getText().trim(),
                tinNumberField.getText().trim(),
                pagIbigNumberField.getText().trim(),
                basicSalary,
                positionField.getText().trim(),
                departmentField.getText().trim()
            );

            // Add employee to parent frame
            parentFrame.addEmployee(newEmployee);

            // Close the frame
            dispose();
            JOptionPane.showMessageDialog(parentFrame,
                "Employee added successfully!",
                "Success",
                JOptionPane.INFORMATION_MESSAGE);

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this,
                "Please enter a valid number for Basic Salary",
                "Invalid Input",
                JOptionPane.ERROR_MESSAGE);
        }
    }

    private boolean validateFields() {
        // Check if any field is empty
        if (employeeNumberField.getText().trim().isEmpty() ||
            lastNameField.getText().trim().isEmpty() ||
            firstNameField.getText().trim().isEmpty() ||
            sssNumberField.getText().trim().isEmpty() ||
            philHealthNumberField.getText().trim().isEmpty() ||
            tinNumberField.getText().trim().isEmpty() ||
            pagIbigNumberField.getText().trim().isEmpty() ||
            basicSalaryField.getText().trim().isEmpty() ||
            positionField.getText().trim().isEmpty() ||
            departmentField.getText().trim().isEmpty()) {

            JOptionPane.showMessageDialog(this,
                "Please fill in all fields",
                "Validation Error",
                JOptionPane.ERROR_MESSAGE);
            return false;
        }
        return true;
    }
} 