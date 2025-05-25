/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.motorph;

/**
 *
 * @author cherr
 */


import java.io.*;
import java.util.*;
import java.text.DecimalFormat;
import java.time.LocalDate;

public class MotorPH {

    // Path to the csv file containing employee data (inside the resources folder)
    private static final String CSV_FILE_PATH = "/motorph_employee_data.csv";
    // The number of expected fields in the CSV
    private static final int EXPECTED_FIELDS = 19;
    private static final DecimalFormat df = new DecimalFormat("0.00");

    // Attendance file path (inside the resources folder)
    private static final String ATTENDANCE_FILE_PATH = "/motorph_attendance_records.csv";

    public static void main(String[] args) {
        List<Employee> employees = loadEmployees();
        Scanner scanner = new Scanner(System.in);
        
        boolean exitProgram = false;
        
        while (!exitProgram) {
            // Strict employee validation (ID + name)
            Employee selected = validateEmployee(employees, scanner);
            if (selected == null) {
                System.out.println("Validation failed. Exiting.");
                break;
            }

            // Load attendance and process payroll
            AttendanceCalculator calculator = new AttendanceCalculator();
            try {
                calculator.loadAttendanceData(ATTENDANCE_FILE_PATH);
            } catch (IOException e) {
                System.err.println("Error loading attendance data: " + e.getMessage());
            }

            LocalDate now = LocalDate.now();
            AttendanceCalculator.AttendanceReport report = calculator.generateReport(
                selected.getEmpNumber(), 
                now.getYear(), 
                now.getMonthValue()
            );

            boolean backToEmployeeSelection = processEmployeePayroll(selected, scanner, report);
            if (!backToEmployeeSelection) {
                exitProgram = true; // User chose to exit
            }
        }
        
        scanner.close();
        System.out.println("Program terminated.");
    }

    public static Employee validateEmployee(List<Employee> employees, Scanner scanner) {
        int attempts = 0;
        while (attempts < 3) {
            System.out.print("Enter Employee Number (or 'X' to exit): ");
            String inputId = scanner.nextLine().trim();
            
            if (inputId.equalsIgnoreCase("X")) {
                return null;
            }

            System.out.print("Enter Employee Name: ");
            String inputName = scanner.nextLine().trim();

            try {
                int empId = Integer.parseInt(inputId);
                Employee employee = findEmployee(employees, empId);
                if (employee != null && employee.getName().equalsIgnoreCase(inputName)) {
                    return employee;
                }
                System.out.println("Error: ID/Name mismatch.");
            } catch (NumberFormatException e) {
                System.err.println("Invalid employee number format. Please enter numbers only.");
            }
            
            System.out.println("Attempts left: " + (2 - attempts));
            attempts++;
        }
        return null;
    }

    static List<Employee> loadEmployees() {
        try {
            return loadEmployeesFromCSV();
        } catch (Exception e) {
            System.err.println("Error loading CSV. Using backup data.");
            return getHardcodedEmployees();
        }
    }

    private static List<Employee> loadEmployeesFromCSV() throws IOException {
        List<Employee> employees = new ArrayList<>();
        
        try (InputStream is = MotorPH.class.getResourceAsStream(CSV_FILE_PATH);
             BufferedReader br = new BufferedReader(new InputStreamReader(is))) {
            
            br.readLine(); // Skip header
            String line;
            while ((line = br.readLine()) != null) {
                String[] data = parseCSVLine(line);
                if (data.length == EXPECTED_FIELDS) {
                    try {
                        employees.add(createEmployeeFromCSV(data));
                    } catch (NumberFormatException e) {
                        System.err.println("Skipping invalid record: " + line);
                    }
                }
            }
        }
        return employees;
    }

    private static String[] parseCSVLine(String line) {
        return line.split(",(?=(?:[^\"]*\"[^\"]*\")*[^\"]*$)");
    }

    private static Employee createEmployeeFromCSV(String[] data) {
        int empNumber = Integer.parseInt(data[0].trim());
        String name = data[2].trim() + " " + data[1].trim();
        String birthday = data[3].trim();
        String address = data[4].trim();
        String phone = data[5].trim();
        String status = data[10].trim();
        String position = data[11].trim();
        String supervisor = data[12].trim();
        
        double basicSalary = parseDouble(data[13].trim());
        double hourlyRate = parseDouble(data[18].trim());
        double riceSubsidy = parseDouble(data[14].trim());
        double phoneAllowance = parseDouble(data[15].trim());
        double clothingAllowance = parseDouble(data[16].trim());

        return new Employee(
            empNumber, name, birthday, status,
            address, phone, position, supervisor,
            hourlyRate, basicSalary,
            riceSubsidy, phoneAllowance, clothingAllowance
        );
    }

    private static double parseDouble(String value) {
        try {
            return Double.parseDouble(value.replaceAll("[^\\d.]", ""));
        } catch (NumberFormatException e) {
            return 0.0;
        }
    }

    public static Employee findEmployee(List<Employee> employees, int empNumber) {
        return employees.stream()
            .filter(e -> e.getEmpNumber() == empNumber)
            .findFirst()
            .orElse(null);
    }

    private static double calculateLateDeduction(Employee emp, double lateMinutes) {
        // Apply 10-minute grace period
        lateMinutes = Math.max(0, lateMinutes - 10);
        return emp.getHourlyRate() * (lateMinutes / 60.0);
    }

    private static boolean processEmployeePayroll(Employee emp, Scanner scanner, 
                                      AttendanceCalculator.AttendanceReport report) {
        while (true) {
            // Print employee details once
            emp.printEmployeeDetails();

            System.out.println("\n--- Attendance Summary ---");
            if (report == null || report.getTotalWorkedHours() == 0) {
                System.out.println("No attendance data available for this period");
            } else {
                System.out.printf("Total Hours: %.2f | Overtime: %.2f | Late: %.2f hours\n",
                    report.getTotalWorkedHours(),
                    report.getOvertimeHours(),
                    report.getLateHours());
            }

            System.out.print("\nEnter week number (1-4), 'B' to go back, or 'X' to exit: ");
            String input = scanner.nextLine().trim();

            if (input.equalsIgnoreCase("B")) {
                return true; // Go back to employee selection
            } else if (input.equalsIgnoreCase("X")) {
                return false; // Exit the program
            }

            try {
                int weekNumber = Integer.parseInt(input);
                if (weekNumber < 1 || weekNumber > 4) {
                    System.out.println("Invalid week number. Please enter 1-4.");
                    continue;
                }

                double regularHours = report != null ? Math.min(report.getTotalWorkedHours() / 4, 40) : 40;
                double overtimeHours = report != null ? Math.max(0, report.getTotalWorkedHours() / 4 - 40) : 0;
                double lateMinutes = report != null ? report.getLateHours() * 60 / 4 : 0;

                // Print payroll summary
                PrintWriter out = new PrintWriter(System.out);
                emp.printPayrollSummary(out, weekNumber, regularHours, overtimeHours, lateMinutes);
                
                if (weekNumber == 4) {
                    DecimalFormat df = new DecimalFormat("#,##0.00");
                    System.out.println("\nNote: Tax shown is 1/4 of the monthly tax calculation");
                    System.out.println("Monthly Tax would be: " + df.format(emp.calculateTax(
                        emp.getBasicSalary() + emp.getRiceSubsidy() + 
                        emp.getPhoneAllowance() + emp.getClothingAllowance()
                    )));
                }

                System.out.println("\n[1] View another week");
                System.out.println("[2] Select another employee");
                System.out.println("[3] Exit program");
                System.out.print("Enter your choice: ");

                String menuChoice = scanner.nextLine();
                if (!menuChoice.matches("[1-3]")) {
                    System.out.println("Invalid choice. Please enter 1-3.");
                    continue;
                }
                
                switch (menuChoice) {
                    case "1": continue;
                    case "2": return true;
                    case "3": return false;
                }

            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a number between 1-4, 'B' or 'X'.");
            }
        }
    }
    
    // Hardcoded employee data used as a fallback in case of CSV load failure.
    private static List<Employee> getHardcodedEmployees() {
        List<Employee> employees = new ArrayList<>();
        
        employees.add(new Employee(1, "Manuel III Garcia", "1983-10-11", "Regular", 
            "Valero Carpark Building Valero Street 1227, Makati City", "966-860-270", 
            "Chief Executive Officer", "N/A", 535.71, 90000, 1500, 2000, 1000));

        employees.add(new Employee(2, "Antonio Lim", "1988-06-19", "Regular", 
            "San Antonio De Padua 2, Block 1 Lot 8 and 2, Dasmarinas, Cavite", "171-867-411", 
            "Chief Operating Officer", "Manuel Garcia III", 357.14, 60000, 1500, 2000, 1000));

        employees.add(new Employee(3, "Bianca Sofia Aquino", "1989-08-04", "Regular", 
            "Rm. 402 4/F Jiao Building Timog Avenue Cor. Quezon Avenue, Quezon City", "966-889-370", 
            "Chief Finance Officer", "Manuel Garcia III", 357.14, 60000, 1500, 2000, 1000));

        employees.add(new Employee(4, "Isabella Reyes", "1994-06-16", "Regular", 
            "460 Solanda Street Intramuros, Manila", "786-868-477", 
            "Chief Marketing Officer", "Manuel Garcia III", 357.14, 60000, 1500, 2000, 1000));

        employees.add(new Employee(5, "Eduard Hernandez", "1989-09-23", "Regular", 
            "National Highway, Gingoog, Misamis Occidental", "088-861-012", 
            "IT Operations and Systems", "Antonio Lim", 313.51, 52670, 1500, 1000, 1000));

        employees.add(new Employee(6, "Andrea Mae Villanueva", "1988-02-14", "Regular", 
            "17/85 Stracke Via Suite 042, Poblacion, Las Piñas 4783 Dinagat Islands", "918-621-603", 
            "HR Manager", "Antonio Lim", 313.51, 52670, 1500, 1000, 1000));

        employees.add(new Employee(7, "Brad San Jose", "1996-03-15", "Regular", 
            "99 Strosin Hills, Poblacion, Bislig 5340 Tawi-Tawi", "797-009-261", 
            "HR Team Leader", "Andrea Mae Villanueva", 255.80, 42975, 1500, 800, 800));

        employees.add(new Employee(8, "Alice Romualdez", "1992-05-14", "Regular", 
            "12A/33 Upton Isle Apt. 420, Roxas City 1814 Surigao del Norte", "983-606-799", 
            "HR Rank and File", "Brad San Jose", 133.93, 22500, 1500, 500, 500));

        employees.add(new Employee(9, "Rosie Atienza", "1948-09-24", "Regular", 
            "90A Dibbert Terrace Apt. 190, San Lorenzo 6056 Davao del Norte", "266-036-427", 
            "HR Rank and File", "Brad San Jose", 133.93, 22500, 1500, 500, 500));

        employees.add(new Employee(10, "Roderick Alvaro", "1988-03-30", "Regular", 
            "#284 T. Morato corner, Scout Rallos Street, Quezon City", "053-381-386", 
            "Accounting Head", "Bianca Sofia Aquino", 313.51, 52670, 1500, 1000, 1000));

        employees.add(new Employee(11, "Anthony Salcedo", "1993-09-14", "Regular", 
            "93/54 Shanahan Alley Apt. 183, Santo Tomas 1572 Masbate", "070-766-300", 
            "Payroll Manager", "Roderick Alvaro", 302.53, 50825, 1500, 1000, 1000));

        employees.add(new Employee(12, "Josie Lopez", "1987-01-14", "Regular", 
            "49 Springs Apt. 266, Poblacion, Taguig 3200 Occidental Mindoro", "478-355-427", 
            "Payroll Team Leader", "Anthony Salcedo", 229.02, 38475, 1500, 800, 800));

        employees.add(new Employee(13, "Martha Farala", "1942-01-11", "Regular", 
            "42/25 Sawayn Stream, Ubay 1208 Zamboanga del Norte", "329-034-366", 
            "Payroll Rank and File", "Anthony Salcedo", 142.86, 24000, 1500, 500, 500));

        employees.add(new Employee(14, "Leila Martinez", "1970-07-11", "Regular", 
            "37/46 Kulas Roads, Maragondon 0962 Quirino", "877-110-749", 
            "Payroll Rank and File", "Anthony Salcedo", 142.86, 24000, 1500, 500, 500));

        employees.add(new Employee(15, "Fredrick Romualdez", "1985-03-10", "Regular", 
            "22A/52 Lubowitz Meadows, Pililla 4895 Zambales", "023-079-009", 
            "Account Manager", "Antonio Lim", 318.45, 53500, 1500, 1000, 1000));

        employees.add(new Employee(16, "Christian Mata", "1987-10-21", "Regular", 
            "90 O'Keefe Spur Apt. 379, Catigbian 2772 Sulu", "783-776-744", 
            "Account Team Leader", "Fredrick Romualdez", 255.80, 42975, 1500, 800, 800));

        employees.add(new Employee(17, "Selena De Leon", "1975-02-20", "Regular", 
            "89A Armstrong Trace, Compostela 7874 Maguindanao", "975-432-139", 
            "Account Team Leader", "Fredrick Romualdez", 249.11, 41850, 1500, 800, 800));

        employees.add(new Employee(18, "Allison San Jose", "1986-06-24", "Regular", 
            "08 Grant Drive Suite 406, Poblacion, Iloilo City 9186 La Union", "179-075-129", 
            "Account Rank and File", "Christian Mata", 133.93, 22500, 1500, 500, 500));

        employees.add(new Employee(19, "Cydney Rosario", "1996-10-06", "Regular", 
            "93A/21 Berge Points, Tapaz 2180 Quezon", "868-819-912", 
            "Account Rank and File", "Christian Mata", 133.93, 22500, 1500, 500, 500));

        employees.add(new Employee(20, "Mark Bautista", "1991-02-12", "Regular", 
            "65 Murphy Center Suite 094, Poblacion, Palayan 5636 Quirino", "683-725-348", 
            "Account Rank and File", "Christian Mata", 138.39, 23350, 1500, 500, 500));

        employees.add(new Employee(21, "Darlene Lazaro", "1985-11-25", "Probationary", 
            "47A/94 Larkin Plaza Apt. 179, Poblacion, Caloocan 2751 Quirino", "740-721-558", 
            "Account Rank and File", "Christian Mata", 138.39, 23250, 1500, 500, 500));

        employees.add(new Employee(22, "Kolby Delos Santos", "1980-02-26", "Probationary", 
            "06A Gulgowski Extensions, Bongabon 6085 Zamboanga del Sur", "739-443-033", 
            "Account Rank and File", "Christian Mata", 142.86, 24000, 1500, 500, 500));

        employees.add(new Employee(23, "Vella Santos", "1983-12-31", "Probationary", 
            "99A Padberg Spring, Poblacion, Mabalacat 3959 Lanao del Sur", "955-879-269", 
            "Account Rank and File", "Christian Mata", 133.93, 22500, 1500, 500, 500));

        employees.add(new Employee(24, "Tomas Del Rosario", "1978-12-18", "Probationary", 
            "80A/48 Ledner Ridges, Poblacion, Kabankalan 8870 Marinduque", "882-550-989", 
            "Account Rank and File", "Christian Mata", 133.93, 22500, 1500, 500, 500));

        employees.add(new Employee(25, "Jacklyn Tolentino", "1984-05-19", "Probationary", 
            "96/48 Watsica Flats Suite 734, Poblacion, Malolos 1844 Ifugao", "675-757-366", 
            "Account Rank and File", "Selena De Leon", 142.86, 24000, 1500, 500, 500));

        employees.add(new Employee(26, "Percival Gutierrez", "1970-12-18", "Probationary", 
            "58A Wilderman Walks, Poblacion, Digos 5822 Davao del Sur", "512-899-876", 
            "Account Rank and File", "Selena De Leon", 147.32, 24750, 1500, 500, 500));

        employees.add(new Employee(27, "Garfield Manalaysay", "1986-08-28", "Probationary", 
            "60 Goyette Valley Suite 219, Poblacion, Tabuk 3159 Lanao del Sur", "948-628-136", 
            "Account Rank and File", "Selena De Leon", 147.32, 24750, 1500, 500, 500));

        employees.add(new Employee(28, "Lizeth Villegas", "1981-12-12", "Probationary", 
            "66/77 Mann Views, Luisiana 1263 Dinagat Islands", "332-372-215", 
            "Account Rank and File", "Selena De Leon", 142.86, 24000, 1500, 500, 500));

        employees.add(new Employee(29, "Carol Ramos", "1978-08-20", "Probationary", 
            "72/70 Stamm Spurs, Bustos 4550 Iloilo", "250-700-389", 
            "Account Rank and File", "Selena De Leon", 133.93, 22500, 1500, 500, 500));

        employees.add(new Employee(30, "Emelia Maceda", "1973-04-14", "Probationary", 
            "50A/83 Bahringer Oval Suite 145, Kiamba 7688 Nueva Ecija", "973-358-041", 
            "Account Rank and File", "Selena De Leon", 133.93, 22500, 1500, 500, 500));

        employees.add(new Employee(31, "Delia Aguilar", "1989-01-27", "Probationary", 
            "95 Cremin Junction, Surallah 2809 Cotabato", "529-705-439", 
            "Account Rank and File", "Selena De Leon", 133.93, 22500, 1500, 500, 500));

        employees.add(new Employee(32, "John Rafael Castro", "1992-02-09", "Regular", 
            "Hi-way, Yati, Liloan Cebu", "332-424-955", 
            "Sales & Marketing", "Isabella Reyes", 313.51, 52670, 1500, 1000, 1000));

        employees.add(new Employee(33, "Carlos Ian Martinez", "1990-11-16", "Regular", 
            "Bulala, Camalaniugan", "078-854-208", 
            "Supply Chain and Logistics", "Isabella Reyes", 313.51, 52670, 1500, 1000, 1000));

        employees.add(new Employee(34, "Beatriz Santos", "1990-08-07", "Regular", 
            "Agapita Building, Metro Manila", "526-639-511", 
            "Customer Service and Relations", "Isabella Reyes", 313.51, 52670, 1500, 1000, 1000));

        return employees;
    }
}