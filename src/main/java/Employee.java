public class Employee {
    private String employeeNumber;
    private String lastName;
    private String firstName;
    private String sssNumber;
    private String philHealthNumber;
    private String tinNumber;
    private String pagIbigNumber;
    private double basicSalary;
    private String position;
    private String department;

    public Employee(String employeeNumber, String lastName, String firstName, 
                   String sssNumber, String philHealthNumber, String tinNumber, 
                   String pagIbigNumber, double basicSalary, String position, String department) {
        this.employeeNumber = employeeNumber;
        this.lastName = lastName;
        this.firstName = firstName;
        this.sssNumber = sssNumber;
        this.philHealthNumber = philHealthNumber;
        this.tinNumber = tinNumber;
        this.pagIbigNumber = pagIbigNumber;
        this.basicSalary = basicSalary;
        this.position = position;
        this.department = department;
    }

    // Getters
    public String getEmployeeNumber() { return employeeNumber; }
    public String getLastName() { return lastName; }
    public String getFirstName() { return firstName; }
    public String getSssNumber() { return sssNumber; }
    public String getPhilHealthNumber() { return philHealthNumber; }
    public String getTinNumber() { return tinNumber; }
    public String getPagIbigNumber() { return pagIbigNumber; }
    public double getBasicSalary() { return basicSalary; }
    public String getPosition() { return position; }
    public String getDepartment() { return department; }

    // Convert to CSV format
    public String toCSV() {
        return String.format("%s,%s,%s,%s,%s,%s,%s,%.2f,%s,%s",
            employeeNumber, lastName, firstName, sssNumber, philHealthNumber,
            tinNumber, pagIbigNumber, basicSalary, position, department);
    }

    // Create Employee from CSV line
    public static Employee fromCSV(String line) {
        String[] parts = line.split(",");
        return new Employee(
            parts[0], parts[1], parts[2], parts[3], parts[4],
            parts[5], parts[6], Double.parseDouble(parts[7]), parts[8], parts[9]
        );
    }
} 