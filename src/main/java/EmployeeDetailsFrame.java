import javax.swing.*;
import java.awt.*;
import java.text.DecimalFormat;

public class EmployeeDetailsFrame extends JFrame {
    private final Employee employee;
    private JComboBox<String> monthComboBox;
    private JPanel detailsPanel;
    private JPanel salaryPanel;
    private final DecimalFormat df = new DecimalFormat("#,##0.00");

    public EmployeeDetailsFrame(Employee employee) {
        this.employee = employee;
        setTitle("Employee Details - " + employee.getFirstName() + " " + employee.getLastName());
        setSize(600, 800);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        initializeComponents();
        setVisible(true);
    }

    private void initializeComponents() {
        setLayout(new BorderLayout());

        // Employee info panel
        detailsPanel = new JPanel(new GridLayout(0, 2, 10, 5));
        detailsPanel.setBorder(BorderFactory.createTitledBorder("Employee Information"));
        addEmployeeDetails();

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

        // Layout setup
        JPanel centerPanel = new JPanel(new BorderLayout());
        centerPanel.add(detailsPanel, BorderLayout.NORTH);
        centerPanel.add(salaryPanel, BorderLayout.CENTER);

        add(new JScrollPane(centerPanel), BorderLayout.CENTER);
        add(computePanel, BorderLayout.NORTH);

        // Button listener
        computeButton.addActionListener(e -> computeSalary());
    }

    private void addEmployeeDetails() {
        detailsPanel.add(new JLabel("Employee Number:"));
        detailsPanel.add(new JLabel(employee.getEmployeeNumber()));

        detailsPanel.add(new JLabel("Last Name:"));
        detailsPanel.add(new JLabel(employee.getLastName()));

        detailsPanel.add(new JLabel("First Name:"));
        detailsPanel.add(new JLabel(employee.getFirstName()));

        detailsPanel.add(new JLabel("Birthday:"));
        detailsPanel.add(new JLabel(employee.getBirthday()));

        detailsPanel.add(new JLabel("Address:"));
        detailsPanel.add(new JLabel(employee.getAddress()));

        detailsPanel.add(new JLabel("Phone Number:"));
        detailsPanel.add(new JLabel(employee.getPhoneNumber()));

        detailsPanel.add(new JLabel("SSS Number:"));
        detailsPanel.add(new JLabel(employee.getSssNumber()));

        detailsPanel.add(new JLabel("PhilHealth Number:"));
        detailsPanel.add(new JLabel(employee.getPhilHealthNumber()));

        detailsPanel.add(new JLabel("TIN Number:"));
        detailsPanel.add(new JLabel(employee.getTinNumber()));

        detailsPanel.add(new JLabel("Pag-IBIG Number:"));
        detailsPanel.add(new JLabel(employee.getPagIbigNumber()));

        detailsPanel.add(new JLabel("Status:"));
        detailsPanel.add(new JLabel(employee.getStatus()));

        detailsPanel.add(new JLabel("Position:"));
        detailsPanel.add(new JLabel(employee.getPosition()));

        detailsPanel.add(new JLabel("Immediate Supervisor:"));
        detailsPanel.add(new JLabel(employee.getImmediateSupervisor()));

        detailsPanel.add(new JLabel("Basic Salary:"));
        detailsPanel.add(new JLabel("₱" + df.format(employee.getBasicSalary())));

        detailsPanel.add(new JLabel("Rice Subsidy:"));
        detailsPanel.add(new JLabel("₱" + df.format(employee.getRiceSubsidy())));

        detailsPanel.add(new JLabel("Phone Allowance:"));
        detailsPanel.add(new JLabel("₱" + df.format(employee.getPhoneAllowance())));

        detailsPanel.add(new JLabel("Clothing Allowance:"));
        detailsPanel.add(new JLabel("₱" + df.format(employee.getClothingAllowance())));

        detailsPanel.add(new JLabel("Gross Semi-monthly Rate:"));
        detailsPanel.add(new JLabel("₱" + df.format(employee.getGrossSemiMonthlyRate())));

        detailsPanel.add(new JLabel("Hourly Rate:"));
        detailsPanel.add(new JLabel("₱" + df.format(employee.getHourlyRate())));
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
