/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.motorph;

/**
 *
 * @author cherr
 */


import java.io.FileReader;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.*;
import java.text.DecimalFormat;
import com.mycompany.motorph.Employee;


public class MotorPH {

    private static final DecimalFormat f = new DecimalFormat("0.00");

    // Path to the CSV file
    private static final String CSV_FILE_PATH = "/motorph_employee_data.csv";

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Fetch employee data from CSV file or fallback to hardcoded employees
        List<Employee> employees = new ArrayList<>();

        try {
            // Try fetching from CSV first
            employees = getEmployeesFromCSV();
            System.out.println("Employee data loaded from CSV.");
        } catch (Exception e) {
            System.out.println("Failed to load from CSV. Using hardcoded employee data.");
            employees = getHardcodedEmployees();
        }

        System.out.print("Enter the employee number: ");
        int choice = scanner.nextInt();

        // Find the employee from the list by employee number
        Employee selectedEmployee = findEmployeeByNumber(employees, choice);
        if (selectedEmployee != null) {
            // Input for hours worked and overtime
            System.out.print("Enter hours worked: ");
            double hoursWorked = scanner.nextDouble();
            System.out.print("Enter overtime hours: ");
            double overtimeHours = scanner.nextDouble();

            // Calculate net salary based on hours worked and overtime hours
            double netSalary = selectedEmployee.calculateNetSalary(hoursWorked, overtimeHours);

            // Print employee details and salary details
            selectedEmployee.printEmployeeDetails(netSalary, hoursWorked, overtimeHours);
            System.out.println("Net Salary: " + f.format(netSalary));
        } else {
            System.out.println("Employee not found.");
        }

        scanner.close();
    }

    // Method to find employee by their number
    private static Employee findEmployeeByNumber(List<Employee> employees, int empNumber) {
        for (Employee employee : employees) {
            if (employee.getEmpNumber() == empNumber) {
                return employee;  // Return the employee if found
            }
        }
        return null; // Return null if employee is not found
    }

private static final int EXPECTED_NUMBER_OF_FIELDS = 19;

// Method to find employee by their number
private static List<Employee> getEmployeesFromCSV() throws IOException {
    List<Employee> employees = new ArrayList<>();
    
    // Load the CSV file as a resource
    try (InputStream inputStream = MotorPH.class.getClassLoader().getResourceAsStream("motorph_employee_data.csv")) {
        if (inputStream == null) {
            System.out.println("File not found! Please check the file path.");
            return employees;  // Return an empty list if file is not found
        }
        
        try (BufferedReader br = new BufferedReader(new InputStreamReader(inputStream))) {
            String line;
            br.readLine(); // Skip the header row if any
            
            while ((line = br.readLine()) != null) {
                String[] data = line.split(",(?=(?:[^\"]*\"[^\"]*\")*[^\"]*$)");

                // Debug: Print the line being processed
                // System.out.println("Processing line: " + line);
                
                // Check if the number of fields is correct
                if (data.length != EXPECTED_NUMBER_OF_FIELDS) {
                        System.out.println("Skipping line with incorrect data format: " + line);
                        continue; // Skip lines that do not have the expected number of fields
                    }
                
                // Parse employee fields safely
                try {
                    int empNumber = Integer.parseInt(data[0].trim());
                    String lastName = data[1].trim();
                    String firstName = data[2].trim();
                    String birthday = data[3].trim();
                    String address = data[4].trim();
                    String phoneNumber = data[5].trim();
                    //String sss = data[6].trim();
                    //String philHealth = data[7].trim();
                    //String tin = data[8].trim();
                    //String pagibig = data[9].trim();
                    String status = data[10].trim();
                    String position = data[11].trim();
                    String supervisor = data[12].trim();
                    
                    // parse contributions values into the employee class
                    double[] contributions = new double[4];
                    contributions[0] = parseDoubleSafe(data[6].trim()); // SSS
                    contributions[1] = parseDoubleSafe(data[7].trim()); // Philhealth
                    contributions[2] = parseDoubleSafe(data[8].trim()); // TIN 
                    contributions[3] = parseDoubleSafe(data[9].trim()); // PagIbig

                    // Debugging: Log the numeric values before parsing
                    // System.out.println("Parsing value for basicSalary: " + data[13].trim());

                    double basicSalary = parseDoubleSafe(data[13].trim());
                    double riceSubsidy = parseDoubleSafe(data[14].trim());
                    double phoneAllowance = parseDoubleSafe(data[15].trim());
                    double clothingAllowance = parseDoubleSafe(data[16].trim());
                    double grossSemiMonthlyRate = parseDoubleSafe(data[17].trim());
                    double hourlyRate = parseDoubleSafe(data[18].trim());

                    // Add Employee object with correct parameters
                    employees.add(new Employee(empNumber, firstName + " " + lastName, birthday, status, 
                        address, phoneNumber, position, supervisor, hourlyRate, basicSalary, riceSubsidy, 
                        phoneAllowance, clothingAllowance, new double[]{grossSemiMonthlyRate}));
                } catch (NumberFormatException e) {
                    System.out.println("Error processing line: " + line);
                    e.printStackTrace(); // Will show which line caused the issue
                }
            }
        }
    }
    return employees;
}

   
// Helper method to parse numbers safely
// Helper method to clean and parse a double value safely
private static double parseDoubleSafe(String value) {
    try {
        // Remove any non-numeric characters like dashes and commas
        value = value.replaceAll("[^\\d.]", "").trim(); // Retain only digits and decimal points
        return Double.parseDouble(value);
    } catch (NumberFormatException e) {
        System.out.println("Invalid number format for value: " + value);
        return 0.0;  // Return 0.0 if value is not a valid number
    }
}

    // Hardcoded employee data (fallback when CSV fails to load)
    public static List<Employee> getHardcodedEmployees() {
        List<Employee> employees = new ArrayList<>();
        
        // Initialize employee data
        employees.add(new Employee(1, "Manuel III Garcia", "1983-10-11", "Regular", 
                                   "Valero Carpark Building Valero Street 1227, Makati City", "966-860-270", 
                                   "Chief Executive Officer", "N/A", 535.71, 90000, 1500, 2000, 1000, 
                                   new double[]{1125.00, 2700.00, 1800.00}));
        employees.add(new Employee(2, "Antonio Lim", "1988-06-19", "Regular", 
                                   "San Antonio De Padua 2, Block 1 Lot 8 and 2, Dasmarinas, Cavite", "171-867-411", 
                                   "Chief Operating Officer", "Manuel Garcia III", 357.14, 60000, 1500, 2000, 1000, 
                                   new double[]{1125.00, 1800.00, 1200.00}));
        employees.add(new Employee(3, "Bianca Sofia Aquino", "1989-08-04", "Regular", 
                                   "Rm. 402 4/F Jiao Building Timog Avenue Cor. Quezon Avenue, Quezon City", "966-889-370", 
                                   "Chief Finance Officer", "Manuel Garcia III", 357.14, 60000, 1500, 2000, 1000, 
                                   new double[]{1125.00, 1800.00, 1200.00}));
        employees.add(new Employee(4, "Isabella Reyes", "1994-06-16", "Regular", 
                                   "460 Solanda Street Intramuros, Manila", "786-868-477", 
                                   "Chief Marketing Officer", "Manuel Garcia III", 357.14, 60000, 1500, 2000, 1000, 
                                   new double[]{1125.00, 1800.00, 1200.00}));
        employees.add(new Employee(5, "Eduard Hernandez", "1989-09-23", "Regular", 
                                   "National Highway, Gingoog, Misamis Occidental", "088-861-012", 
                                   "IT Operations and Systems", "Antonio Lim", 313.51, 52670, 1500, 1000, 1000, 
                                   new double[]{1125.00, 1580.10, 1053.40}));
        employees.add(new Employee(6, "Andrea Mae Villanueva", "1988-02-14", "Regular", 
                                   "17/85 Stracke Via Suite 042, Poblacion, Las Piñas 4783 Dinagat Islands", "918-621-603", 
                                   "HR Manager", "Antonio Lim", 313.51, 52670, 1500, 1000, 1000, 
                                   new double[]{1125.00, 1580.10, 1053.40}));
        employees.add(new Employee(7, "Brad San Jose", "1996-03-15", "Regular", 
                                   "99 Strosin Hills, Poblacion, Bislig 5340 Tawi-Tawi", "797-009-261", 
                                   "HR Team Leader", "Andrea Mae Villanueva", 255.80, 42975, 1500, 800, 800, 
                                   new double[]{1035.00, 1289.25, 859.50}));
        employees.add(new Employee(8, "Alice Romualdez", "1992-05-14", "Regular", 
                                   "12A/33 Upton Isle Apt. 420, Roxas City 1814 Surigao del Norte", "983-606-799", 
                                   "HR Rank and File", "Brad San Jose", 133.93, 22500, 1500, 500, 500, 
                                   new double[]{1125.00, 675.00, 450.00}));
        employees.add(new Employee(9, "Rosie Atienza", "1948-09-24", "Regular", 
                                   "90A Dibbert Terrace Apt. 190, San Lorenzo 6056 Davao del Norte", "266-036-427", 
                                   "HR Rank and File", "Brad San Jose", 133.93, 22500, 1500, 500, 500, 
                                   new double[]{1125.00, 675.00, 450.00}));
        employees.add(new Employee(10, "Roderick Alvaro", "1988-03-30", "Regular", 
                                   "#284 T. Morato corner, Scout Rallos Street, Quezon City", "053-381-386", 
                                   "Accounting Head", "Bianca Sofia Aquino", 313.51, 52670, 1500, 1000, 1000, 
                                   new double[]{1125.00, 1580.10, 1053.40}));
        employees.add(new Employee(11, "Anthony Salcedo", "1993-09-14", "Regular", 
                                   "93/54 Shanahan Alley Apt. 183, Santo Tomas 1572 Masbate", "070-766-300", 
                                   "Payroll Manager", "Roderick Alvaro", 302.53, 50825, 1500, 1000, 1000, 
                                   new double[]{1125.00, 1524.75, 1016.50}));
        employees.add(new Employee(12, "Josie Lopez", "1987-01-14", "Regular", 
                                   "49 Springs Apt. 266, Poblacion, Taguig 3200 Occidental Mindoro", "478-355-427", 
                                   "Payroll Team Leader", "Anthony Salcedo", 229.02, 38475, 1500, 800, 800, 
                                   new double[]{1125.00, 1154.25, 769.50}));
        employees.add(new Employee(13, "Martha Farala", "1942-01-11", "Regular", 
                                   "42/25 Sawayn Stream, Ubay 1208 Zamboanga del Norte", "329-034-366", 
                                   "Payroll Rank and File", "Anthony Salcedo", 142.86, 24000, 1500, 500, 500, 
                                   new double[]{1125.00, 720.00, 480.00}));
        employees.add(new Employee(14, "Leila Martinez", "1970-07-11", "Regular", 
                                   "37/46 Kulas Roads, Maragondon 0962 Quirino", "877-110-749", 
                                   "Payroll Rank and File", "Anthony Salcedo", 142.86, 24000, 1500, 500, 500, 
                                   new double[]{1125.00, 720.00, 480.00}));
        employees.add(new Employee(15, "Fredrick Romualdez", "1985-03-10", "Regular", 
                                   "22A/52 Lubowitz Meadows, Pililla 4895 Zambales", "023-079-009", 
                                   "Account Manager", "Antonio Lim", 318.45, 53500, 1500, 1000, 1000, 
                                   new double[]{1125.00, 1605.00, 1070.00}));
        employees.add(new Employee(16, "Christian Mata", "1987-10-21", "Regular", 
                                   "90 O'Keefe Spur Apt. 379, Catigbian 2772 Sulu", "783-776-744", 
                                   "Account Team Leader", "Fredrick Romualdez", 255.80, 42975, 1500, 800, 800, 
                                   new double[]{1035.00, 1289.25, 859.50}));
        employees.add(new Employee(17, "Selena De Leon", "1975-02-20", "Regular", 
                                   "89A Armstrong Trace, Compostela 7874 Maguindanao", "975-432-139", 
                                   "Account Team Leader", "Fredrick Romualdez", 249.11, 41850, 1500, 800, 800, 
                                   new double[]{1035.00, 1255.50, 837.00}));
        employees.add(new Employee(18, "Allison San Jose", "1986-06-24", "Regular", 
                                   "08 Grant Drive Suite 406, Poblacion, Iloilo City 9186 La Union", "179-075-129", 
                                   "Account Rank and File", "Christian Mata", 133.93, 22500, 1500, 500, 500, 
                                   new double[]{1125.00, 675.00, 450.00}));
        employees.add(new Employee(19, "Cydney Rosario", "1996-10-06", "Regular", 
                                    "93A/21 Berge Points, Tapaz 2180 Quezon", "868-819-912", 
                                    "Account Rank and File", "Christian Mata", 133.93, 22500, 1500, 500, 500, 
                                    new double[]{1125.00, 675.00, 450.00}));
        employees.add(new Employee(20, "Mark Bautista", "1991-02-12", "Regular", 
                                    "65 Murphy Center Suite 094, Poblacion, Palayan 5636 Quirino", "683-725-348", 
                                    "Account Rank and File", "Christian Mata", 138.39, 23350, 1500, 500, 500, 
                                    new double[]{1125.00, 675.00, 450.00}));
        employees.add(new Employee(21, "Darlene Lazaro", "1985-11-25", "Probationary", 
                                    "47A/94 Larkin Plaza Apt. 179, Poblacion, Caloocan 2751 Quirino", "740-721-558", 
                                    "Account Rank and File", "Christian Mata", 138.39, 23250, 1500, 500, 500, 
                                    new double[]{1125.00, 675.00, 450.00}));
        employees.add(new Employee(22, "Kolby Delos Santos", "1980-02-26", "Probationary", 
                                    "06A Gulgowski Extensions, Bongabon 6085 Zamboanga del Sur", "739-443-033", 
                                    "Account Rank and File", "Christian Mata", 142.86, 24000, 1500, 500, 500, 
                                    new double[]{1125.00, 675.00, 450.00}));
        employees.add(new Employee(23, "Vella Santos", "1983-12-31", "Probationary", 
                                    "99A Padberg Spring, Poblacion, Mabalacat 3959 Lanao del Sur", "955-879-269", 
                                    "Account Rank and File", "Christian Mata", 133.93, 22500, 1500, 500, 500, 
                                    new double[]{1125.00, 675.00, 450.00}));
        employees.add(new Employee(24, "Tomas Del Rosario", "1978-12-18", "Probationary", 
                                    "80A/48 Ledner Ridges, Poblacion, Kabankalan 8870 Marinduque", "882-550-989", 
                                    "Account Rank and File", "Christian Mata", 133.93, 22500, 1500, 500, 500, 
                                    new double[]{1125.00, 675.00, 450.00}));
        employees.add(new Employee(25, "Jacklyn Tolentino", "1984-05-19", "Probationary", 
                                    "96/48 Watsica Flats Suite 734, Poblacion, Malolos 1844 Ifugao", "675-757-366", 
                                    "Account Rank and File", "Selena De Leon", 142.86, 24000, 1500, 500, 500, 
                                    new double[]{1125.00, 675.00, 450.00}));
        employees.add(new Employee(26, "Percival Gutierrez", "1970-12-18", "Probationary", 
                                    "58A Wilderman Walks, Poblacion, Digos 5822 Davao del Sur", "512-899-876", 
                                    "Account Rank and File", "Selena De Leon", 147.32, 24750, 1500, 500, 500, 
                                    new double[]{1125.00, 675.00, 450.00}));
        employees.add(new Employee(27, "Garfield Manalaysay", "1986-08-28", "Probationary", 
                                    "60 Goyette Valley Suite 219, Poblacion, Tabuk 3159 Lanao del Sur", "948-628-136", 
                                    "Account Rank and File", "Selena De Leon", 147.32, 24750, 1500, 500, 500, 
                                    new double[]{1125.00, 675.00, 450.00}));
        employees.add(new Employee(28, "Lizeth Villegas", "1981-12-12", "Probationary", 
                                    "66/77 Mann Views, Luisiana 1263 Dinagat Islands", "332-372-215", 
                                    "Account Rank and File", "Selena De Leon", 142.86, 24000, 1500, 500, 500, 
                                    new double[]{1125.00, 675.00, 450.00}));
        employees.add(new Employee(29, "Carol Ramos", "1978-08-20", "Probationary", 
                                    "72/70 Stamm Spurs, Bustos 4550 Iloilo", "250-700-389", 
                                    "Account Rank and File", "Selena De Leon", 133.93, 22500, 1500, 500, 500, 
                                    new double[]{1125.00, 675.00, 450.00}));
        employees.add(new Employee(30, "Emelia Maceda", "1973-04-14", "Probationary", 
                                    "50A/83 Bahringer Oval Suite 145, Kiamba 7688 Nueva Ecija", "973-358-041", 
                                    "Account Rank and File", "Selena De Leon", 133.93, 22500, 1500, 500, 500, 
                                    new double[]{1125.00, 675.00, 450.00}));
        employees.add(new Employee(31, "Delia Aguilar", "1989-01-27", "Probationary", 
                                    "95 Cremin Junction, Surallah 2809 Cotabato", "529-705-439", 
                                    "Account Rank and File", "Selena De Leon", 133.93, 22500, 1500, 500, 500, 
                                    new double[]{1125.00, 675.00, 450.00}));
        employees.add(new Employee(32, "John Rafael Castro", "1992-02-09", "Regular", 
                                    "Hi-way, Yati, Liloan Cebu", "332-424-955", 
                                    "Sales & Marketing", "Isabella Reyes", 313.51, 52670, 1500, 1000, 1000, 
                                    new double[]{1125.00, 675.00, 450.00}));
        employees.add(new Employee(33, "Carlos Ian Martinez", "1990-11-16", "Regular", 
                                    "Bulala, Camalaniugan", "078-854-208", 
                                    "Supply Chain and Logistics", "Isabella Reyes", 313.51, 52670, 1500, 1000, 1000, 
                                    new double[]{1125.00, 675.00, 450.00}));
        employees.add(new Employee(34, "Beatriz Santos", "1990-08-07", "Regular", 
                                    "Agapita Building, Metro Manila", "526-639-511", 
                                    "Customer Service and Relations", "Isabella Reyes", 313.51, 52670, 1500, 1000, 1000, 
                                    new double[]{1125.00, 675.00, 450.00}));

        return employees;
    }
}