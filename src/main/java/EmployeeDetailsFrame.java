import javax.swing.*;
import java.awt.*;
import java.text.DecimalFormat;

public class EmployeeDetailsFrame extends JFrame {
    private final EmployeeManagementSystem parentFrame;
    private final Employee employee;
    private final int employeeIndex;
    private JComboBox<String> monthComboBox;
    private JPanel detailsPanel;
    private JPanel salaryPanel;
    private final DecimalFormat df = new DecimalFormat("#,##0.00");
    private JTextArea infoTextArea;

    public EmployeeDetailsFrame(EmployeeManagementSystem parentFrame, Employee employee, int employeeIndex) {
        this.parentFrame = parentFrame;
        this.employee = employee;
        this.employeeIndex = employeeIndex;
        setTitle("MotorPH - Employee Details - " + employee.getFirstName() + " " + employee.getLastName());
        setSize(600, 800);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        initializeComponents();
        setVisible(true);
    }

    private void initializeComponents() {
        setLayout(new BorderLayout());

        // Employee info textbox
        infoTextArea = new JTextArea(15, 40);
        infoTextArea.setEditable(false);
        infoTextArea.setText(getEmployeeInfoText());
        JScrollPane infoScroll = new JScrollPane(infoTextArea);
        infoScroll.setBorder(BorderFactory.createTitledBorder("Employee Information"));

        // Month selection & compute button
        JPanel computePanel = new JPanel(new FlowLayout());
        String[] months = {
            "January", "February", "March", "April", "May", "June",
            "July", "August", "September", "October", "November", "December"
        };
        monthComboBox = new JComboBox<>(months);
        JButton computeButton = new JButton("Compute Salary");
        computePanel.add(new JLabel("Select Month: "));
        computePanel.add(monthComboBox);
        computePanel.add(computeButton);

        // Salary breakdown panel
        salaryPanel = new JPanel(new GridLayout(0, 2, 10, 5));
        salaryPanel.setBorder(BorderFactory.createTitledBorder("Salary Information"));

        // Update and Delete buttons
        JPanel actionPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        JButton updateButton = new JButton("Update");
        JButton deleteButton = new JButton("Delete");
        actionPanel.add(updateButton);
        actionPanel.add(deleteButton);

        updateButton.addActionListener(e -> {
            new UpdateEmployeeFrame(parentFrame, employee, employeeIndex);
            dispose();
        });
        deleteButton.addActionListener(e -> {
            parentFrame.deleteEmployeeAtIndex(employeeIndex);
            dispose();
        });

        // Layout setup
        JPanel centerPanel = new JPanel(new BorderLayout());
        centerPanel.add(infoScroll, BorderLayout.NORTH);
        centerPanel.add(salaryPanel, BorderLayout.CENTER);
        centerPanel.add(actionPanel, BorderLayout.SOUTH);

        add(new JScrollPane(centerPanel), BorderLayout.CENTER);
        add(computePanel, BorderLayout.NORTH);

        // Button listener
        computeButton.addActionListener(e -> computeSalary());
    }

    private String getEmployeeInfoText() {
        StringBuilder sb = new StringBuilder();
        sb.append("Employee Number: ").append(employee.getEmployeeNumber()).append("\n");
        sb.append("Last Name: ").append(employee.getLastName()).append("\n");
        sb.append("First Name: ").append(employee.getFirstName()).append("\n");
        sb.append("Birthday: ").append(employee.getBirthday()).append("\n");
        sb.append("Address: ").append(employee.getAddress()).append("\n");
        sb.append("Phone Number: ").append(employee.getPhoneNumber()).append("\n");
        sb.append("SSS Number: ").append(employee.getSssNumber()).append("\n");
        sb.append("PhilHealth Number: ").append(employee.getPhilHealthNumber()).append("\n");
        sb.append("TIN Number: ").append(employee.getTinNumber()).append("\n");
        sb.append("Pag-IBIG Number: ").append(employee.getPagIbigNumber()).append("\n");
        sb.append("Status: ").append(employee.getStatus()).append("\n");
        sb.append("Position: ").append(employee.getPosition()).append("\n");
        sb.append("Immediate Supervisor: ").append(employee.getImmediateSupervisor()).append("\n");
        sb.append("Basic Salary: ₱").append(df.format(employee.getBasicSalary())).append("\n");
        sb.append("Rice Subsidy: ₱").append(df.format(employee.getRiceSubsidy())).append("\n");
        sb.append("Phone Allowance: ₱").append(df.format(employee.getPhoneAllowance())).append("\n");
        sb.append("Clothing Allowance: ₱").append(df.format(employee.getClothingAllowance())).append("\n");
        sb.append("Gross Semi-monthly Rate: ₱").append(df.format(employee.getGrossSemiMonthlyRate())).append("\n");
        sb.append("Hourly Rate: ₱").append(df.format(employee.getHourlyRate())).append("\n");
        return sb.toString();
    }

    private void computeSalary() {
        double basicSalary = employee.getBasicSalary();

        // Deductions
        double sss = calculateSSS(basicSalary);
        double philHealth = calculatePhilHealth(basicSalary);
        double pagIbig = calculatePagIbig(basicSalary);
        double withholdingTax = calculateWithholdingTax(basicSalary);
        double totalDeductions = sss + philHealth + pagIbig + withholdingTax;
        double netSalary = basicSalary - totalDeductions;

        // Salary details update
        salaryPanel.removeAll();
        salaryPanel.add(new JLabel("Month:"));
        salaryPanel.add(new JLabel(monthComboBox.getSelectedItem().toString()));
        salaryPanel.add(new JLabel("Basic Salary:"));
        salaryPanel.add(new JLabel("₱" + df.format(basicSalary)));
        salaryPanel.add(new JLabel("SSS Contribution:"));
        salaryPanel.add(new JLabel("₱" + df.format(sss)));
        salaryPanel.add(new JLabel("PhilHealth Contribution:"));
        salaryPanel.add(new JLabel("₱" + df.format(philHealth)));
        salaryPanel.add(new JLabel("Pag-IBIG Contribution:"));
        salaryPanel.add(new JLabel("₱" + df.format(pagIbig)));
        salaryPanel.add(new JLabel("Withholding Tax:"));
        salaryPanel.add(new JLabel("₱" + df.format(withholdingTax)));
        salaryPanel.add(new JLabel("Total Deductions:"));
        salaryPanel.add(new JLabel("₱" + df.format(totalDeductions)));
        salaryPanel.add(new JLabel("Net Salary:"));
        salaryPanel.add(new JLabel("₱" + df.format(netSalary)));

        salaryPanel.revalidate();
        salaryPanel.repaint();
    }

    // Sample deduction formulas
    private double calculateSSS(double salary) {
        return salary * 0.045;
    }

    private double calculatePhilHealth(double salary) {
        return salary * 0.03;
    }

    private double calculatePagIbig(double salary) {
        return Math.min(salary * 0.02, 100);
    }

    private double calculateWithholdingTax(double salary) {
        if (salary <= 20833) return 0;
        else if (salary <= 33333) return (salary - 20833) * 0.20;
        else if (salary <= 66667) return 2500 + (salary - 33333) * 0.25;
        else if (salary <= 166667) return 10833 + (salary - 66667) * 0.30;
        else if (salary <= 666667) return 40833.33 + (salary - 166667) * 0.32;
        else return 200833.33 + (salary - 666667) * 0.35;
    }
}
