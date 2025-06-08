import javax.swing.*;
import java.awt.*;
import java.text.DecimalFormat;

public class EmployeeDetailsFrame extends JFrame {
    private Employee employee;
    private JComboBox<String> monthComboBox;
    private JPanel detailsPanel;
    private JPanel salaryPanel;
    private DecimalFormat df = new DecimalFormat("#,##0.00");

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

        // Create details panel
        detailsPanel = new JPanel(new GridLayout(0, 2, 10, 5));
        detailsPanel.setBorder(BorderFactory.createTitledBorder("Employee Information"));
        addEmployeeDetails();

        // Create month selection and compute panel
        JPanel computePanel = new JPanel(new FlowLayout());
        String[] months = {"January", "February", "March", "April", "May", "June",
                          "July", "August", "September", "October", "November", "December"};
        monthComboBox = new JComboBox<>(months);
        JButton computeButton = new JButton("Compute Salary");
        computePanel.add(new JLabel("Select Month: "));
        computePanel.add(monthComboBox);
        computePanel.add(computeButton);

        // Create salary panel (initially empty)
        salaryPanel = new JPanel(new GridLayout(0, 2, 10, 5));
        salaryPanel.setBorder(BorderFactory.createTitledBorder("Salary Information"));

        // Add components to frame
        JPanel centerPanel = new JPanel(new BorderLayout());
        centerPanel.add(detailsPanel, BorderLayout.NORTH);
        centerPanel.add(salaryPanel, BorderLayout.CENTER);

        add(new JScrollPane(centerPanel), BorderLayout.CENTER);
        add(computePanel, BorderLayout.NORTH);

        // Add compute button listener
        computeButton.addActionListener(e -> computeSalary());
    }

    private void addEmployeeDetails() {
        detailsPanel.add(new JLabel("Employee Number:"));
        detailsPanel.add(new JLabel(employee.getEmployeeNumber()));
        detailsPanel.add(new JLabel("Name:"));
        detailsPanel.add(new JLabel(employee.getFirstName() + " " + employee.getLastName()));
        detailsPanel.add(new JLabel("Position:"));
        detailsPanel.add(new JLabel(employee.getPosition()));
        detailsPanel.add(new JLabel("Department:"));
        detailsPanel.add(new JLabel(employee.getDepartment()));
        detailsPanel.add(new JLabel("Basic Salary:"));
        detailsPanel.add(new JLabel("₱" + df.format(employee.getBasicSalary())));
        detailsPanel.add(new JLabel("SSS Number:"));
        detailsPanel.add(new JLabel(employee.getSssNumber()));
        detailsPanel.add(new JLabel("PhilHealth Number:"));
        detailsPanel.add(new JLabel(employee.getPhilHealthNumber()));
        detailsPanel.add(new JLabel("TIN:"));
        detailsPanel.add(new JLabel(employee.getTinNumber()));
        detailsPanel.add(new JLabel("Pag-IBIG Number:"));
        detailsPanel.add(new JLabel(employee.getPagIbigNumber()));
    }

    private void computeSalary() {
        double basicSalary = employee.getBasicSalary();
        
        // Calculate deductions
        double sssDeduction = calculateSSS(basicSalary);
        double philHealthDeduction = calculatePhilHealth(basicSalary);
        double pagIbigDeduction = calculatePagIbig(basicSalary);
        double withHoldingTax = calculateWithholdingTax(basicSalary);
        
        // Calculate total deductions and net salary
        double totalDeductions = sssDeduction + philHealthDeduction + pagIbigDeduction + withHoldingTax;
        double netSalary = basicSalary - totalDeductions;

        // Update salary panel
        salaryPanel.removeAll();
        
        // Add salary details
        salaryPanel.add(new JLabel("Month:"));
        salaryPanel.add(new JLabel(monthComboBox.getSelectedItem().toString()));
        salaryPanel.add(new JLabel("Basic Salary:"));
        salaryPanel.add(new JLabel("₱" + df.format(basicSalary)));
        salaryPanel.add(new JLabel("SSS Contribution:"));
        salaryPanel.add(new JLabel("₱" + df.format(sssDeduction)));
        salaryPanel.add(new JLabel("PhilHealth Contribution:"));
        salaryPanel.add(new JLabel("₱" + df.format(philHealthDeduction)));
        salaryPanel.add(new JLabel("Pag-IBIG Contribution:"));
        salaryPanel.add(new JLabel("₱" + df.format(pagIbigDeduction)));
        salaryPanel.add(new JLabel("Withholding Tax:"));
        salaryPanel.add(new JLabel("₱" + df.format(withHoldingTax)));
        salaryPanel.add(new JLabel("Total Deductions:"));
        salaryPanel.add(new JLabel("₱" + df.format(totalDeductions)));
        salaryPanel.add(new JLabel("Net Salary:"));
        salaryPanel.add(new JLabel("₱" + df.format(netSalary)));

        // Refresh the panel
        salaryPanel.revalidate();
        salaryPanel.repaint();
    }

    // Sample computation methods (you may need to adjust these based on actual requirements)
    private double calculateSSS(double basicSalary) {
        return basicSalary * 0.045; // 4.5% contribution
    }

    private double calculatePhilHealth(double basicSalary) {
        return basicSalary * 0.03; // 3% contribution
    }

    private double calculatePagIbig(double basicSalary) {
        return Math.min(basicSalary * 0.02, 100); // 2% contribution, max of 100
    }

    private double calculateWithholdingTax(double basicSalary) {
        // Simple tax computation (you may need to adjust based on actual tax brackets)
        if (basicSalary <= 20833) {
            return 0;
        } else if (basicSalary <= 33333) {
            return (basicSalary - 20833) * 0.20;
        } else if (basicSalary <= 66667) {
            return 2500 + (basicSalary - 33333) * 0.25;
        } else if (basicSalary <= 166667) {
            return 10833 + (basicSalary - 66667) * 0.30;
        } else if (basicSalary <= 666667) {
            return 40833.33 + (basicSalary - 166667) * 0.32;
        } else {
            return 200833.33 + (basicSalary - 666667) * 0.35;
        }
    }
} 