/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.motorph;

/**
 *
 * @author cherr
 */

import java.text.DecimalFormat;

public class Employee {
    // employee details and salary related fields
    private int empNumber;
    private String name;
    private String birthday;
    private String status;
    private String address;
    private String phoneNumber;
    private String position;
    private String supervisor;
    private double hourlyRate;
    private double basicSalary;
    private double riceSubsidy;
    private double phoneAllowance;
    private double clothingAllowance;
    private double[] contributions; // SSS, Philhealth, Pag-ibig, etc.
    
    // BIR 2024 Tax Brackets (Monthly)
    private static final double TAX_FREE = 20833;
    private static final double[] BRACKETS = {33333, 66667, 166667, 666667};
    private static final double[] BASE_TAX = {0, 2500, 10833, 40833.33, 200833.33};
    private static final double[] RATES = {0.20, 0.25, 0.30, 0.32, 0.35};

    // constructor to initialize employee object with all necessary details
    public Employee(int empNumber, String name, String birthday, String status,
                   String address, String phoneNumber, String position,
                   String supervisor, double hourlyRate, double basicSalary,
                   double riceSubsidy, double phoneAllowance,
                   double clothingAllowance, double[] contributions) {
        this.empNumber = empNumber;
        this.name = name;
        this.birthday = birthday;
        this.status = status;
        this.address = address;
        this.phoneNumber = phoneNumber;
        this.position = position;
        this.supervisor = supervisor;
        this.hourlyRate = hourlyRate;
        this.basicSalary = basicSalary;
        this.riceSubsidy = riceSubsidy;
        this.phoneAllowance = phoneAllowance;
        this.clothingAllowance = clothingAllowance;
        this.contributions = contributions;
    }

    // Getter methods 
    public int getEmpNumber() { return empNumber; }
    public String getName() { return name; }
    public String getBirthday() { return birthday; }
    public String getStatus() { return status; }
    public String getAddress() { return address; }
    public String getPhoneNumber() { return phoneNumber; }
    public String getPosition() { return position; }
    public String getSupervisor() { return supervisor; }
    public double getHourlyRate() { return hourlyRate; }
    public double getBasicSalary() { return basicSalary; }
    public double getRiceSubsidy() { return riceSubsidy; }
    public double getPhoneAllowance() { return phoneAllowance; }
    public double getClothingAllowance() { return clothingAllowance; }
    public double[] getContributions() { return contributions; }
    
    // Salary Calculations
    public double calculateGrossSalary(double hoursWorked, double overtimeHours) {
        return (hoursWorked * hourlyRate) + (overtimeHours * hourlyRate * 1.25);
    }

    // calculate total deductions 
    public double calculateSSS() {
    double monthlySalary = basicSalary;
    double contribution = 0;

    // map salary to its corresponding contribution based on the provided ranges
    if (monthlySalary < 3250) {
        contribution = 135.00;
    } else if (monthlySalary >= 3250 && monthlySalary < 3750) {
        contribution = 157.50;
    } else if (monthlySalary >= 3750 && monthlySalary < 4250) {
        contribution = 180.00;
    } else if (monthlySalary >= 4250 && monthlySalary < 4750) {
        contribution = 202.50;
    } else if (monthlySalary >= 4750 && monthlySalary < 5250) {
        contribution = 225.00;
    } else if (monthlySalary >= 5250 && monthlySalary < 5750) {
        contribution = 247.50;
    } else if (monthlySalary >= 5750 && monthlySalary < 6250) {
        contribution = 270.00;
    } else if (monthlySalary >= 6250 && monthlySalary < 6750) {
        contribution = 292.50;
    } else if (monthlySalary >= 6750 && monthlySalary < 7250) {
        contribution = 315.00;
    } else if (monthlySalary >= 7250 && monthlySalary < 7750) {
        contribution = 337.50;
    } else if (monthlySalary >= 7750 && monthlySalary < 8250) {
        contribution = 360.00;
    } else if (monthlySalary >= 8250 && monthlySalary < 8750) {
        contribution = 382.50;
    } else if (monthlySalary >= 8750 && monthlySalary < 9250) {
        contribution = 405.00;
    } else if (monthlySalary >= 9250 && monthlySalary < 9750) {
        contribution = 427.50;
    } else if (monthlySalary >= 9750 && monthlySalary < 10250) {
        contribution = 450.00;
    } else if (monthlySalary >= 10250 && monthlySalary < 10750) {
        contribution = 472.50;
    } else if (monthlySalary >= 10750 && monthlySalary < 11250) {
        contribution = 495.00;
    } else if (monthlySalary >= 11250 && monthlySalary < 11750) {
        contribution = 517.50;
    } else if (monthlySalary >= 11750 && monthlySalary < 12250) {
        contribution = 540.00;
    } else if (monthlySalary >= 12250 && monthlySalary < 12750) {
        contribution = 562.50;
    } else if (monthlySalary >= 12750 && monthlySalary < 13250) {
        contribution = 585.00;
    } else if (monthlySalary >= 13250 && monthlySalary < 13750) {
        contribution = 607.50;
    } else if (monthlySalary >= 13750 && monthlySalary < 14250) {
        contribution = 630.00;
    } else if (monthlySalary >= 14250 && monthlySalary < 14750) {
        contribution = 652.50;
    } else if (monthlySalary >= 14750 && monthlySalary < 15250) {
        contribution = 675.00;
    } else if (monthlySalary >= 15250 && monthlySalary < 15750) {
        contribution = 697.50;
    } else if (monthlySalary >= 15750 && monthlySalary < 16250) {
        contribution = 720.00;
    } else if (monthlySalary >= 16250 && monthlySalary < 16750) {
        contribution = 742.50;
    } else if (monthlySalary >= 16750 && monthlySalary < 17250) {
        contribution = 765.00;
    } else if (monthlySalary >= 17250 && monthlySalary < 17750) {
        contribution = 787.50;
    } else if (monthlySalary >= 17750 && monthlySalary < 18250) {
        contribution = 810.00;
    } else if (monthlySalary >= 18250 && monthlySalary < 18750) {
        contribution = 832.50;
    } else if (monthlySalary >= 18750 && monthlySalary < 19250) {
        contribution = 855.00;
    } else if (monthlySalary >= 19250 && monthlySalary < 19750) {
        contribution = 877.50;
    } else if (monthlySalary >= 19750 && monthlySalary < 20250) {
        contribution = 900.00;
    } else if (monthlySalary >= 20250 && monthlySalary < 20750) {
        contribution = 922.50;
    } else if (monthlySalary >= 20750 && monthlySalary < 21250) {
        contribution = 945.00;
    } else if (monthlySalary >= 21250 && monthlySalary < 21750) {
        contribution = 967.50;
    } else if (monthlySalary >= 21750 && monthlySalary < 22250) {
        contribution = 990.00;
    } else if (monthlySalary >= 22250 && monthlySalary < 22750) {
        contribution = 1012.50;
    } else if (monthlySalary >= 22750 && monthlySalary < 23250) {
        contribution = 1035.00;
    } else if (monthlySalary >= 23250 && monthlySalary < 23750) {
        contribution = 1057.50;
    } else if (monthlySalary >= 23750 && monthlySalary < 24250) {
        contribution = 1080.00;
    } else if (monthlySalary >= 24250 && monthlySalary < 24750) {
        contribution = 1102.50;
    } else if (monthlySalary >= 24750) {
        contribution = 1125.00;
    }

    // Convert the monthly contribution to weekly and return
    return contribution / 4;
}

    public double calculatePhilhealth() {
        double monthlyPremium;
    if (basicSalary <= 60000) {
        monthlyPremium = basicSalary * 0.03;
    } else {
        monthlyPremium = 1800;
    }
    return (monthlyPremium / 2) / 4;
}

    public double calculatePagibig() {
    double monthlySalary = basicSalary;
    double employeeContribution = 0;
    double employerContribution = 0;

    if (monthlySalary >= 1000 && monthlySalary <= 1500) {
        // 1% for employee and 2% for employer, totaling 3%
        employeeContribution = monthlySalary * 0.01;
        employerContribution = monthlySalary * 0.02;
    } else if (monthlySalary > 1500) {
        // 2% for employee and 2% for employer, totaling 4%
        employeeContribution = monthlySalary * 0.02;
        employerContribution = monthlySalary * 0.02;
    }

    // Total contribution (employee + employer)
    double totalContribution = employeeContribution + employerContribution;
    
    return totalContribution / 4; // Return weekly contribution (as per the previous logic)
}

    // Method to calculate total deductions (SSS + Philhealth + Pagibig)
    public double calculateDeductions() {
        return calculateSSS() + calculatePhilhealth() + calculatePagibig();
    }

    // Tax calculation
    public double calculateTax(double weeklyGross) {
        double monthlyGross = weeklyGross * 4;
        double monthlyDeductions = (calculateSSS() + calculatePhilhealth() + calculatePagibig()) * 4;
        double taxableIncome = monthlyGross - monthlyDeductions;
        double monthlyTax = 0;

        if (taxableIncome > TAX_FREE) {
            for (int i = 0; i < BRACKETS.length; i++) {
                if (taxableIncome < BRACKETS[i]) {
                    monthlyTax = BASE_TAX[i] + 
                                 (taxableIncome - (i == 0 ? TAX_FREE : BRACKETS[i-1])) * RATES[i];
                    break;
                }
            }
            if (taxableIncome >= BRACKETS[BRACKETS.length-1]) {
                monthlyTax = BASE_TAX[BASE_TAX.length-1] + 
                           (taxableIncome - BRACKETS[BRACKETS.length-1]) * RATES[RATES.length-1];
            }
        }
        return monthlyTax / 4; // return weekly tax
    }
    
    public double calculateNetSalary(double hoursWorked, double overtimeHours) {
        double gross = calculateGrossSalary(hoursWorked, overtimeHours);
        double tax = calculateTax(gross);
        double deductions = calculateDeductions();
        double net = gross - tax - deductions;
        return net < 0 ? 0 : net;
    }

    public void printEmployeeDetails(double netSalary, double hoursWorked, double overtimeHours) {
        DecimalFormat f = new DecimalFormat("0.00");
        double grossSalary = calculateGrossSalary(hoursWorked, overtimeHours);
        double tax = calculateTax(grossSalary);

        System.out.println("=====================================");
        System.out.println("          Employee Details");
        System.out.println("=====================================");
        System.out.println("Employee Number: " + empNumber);
        System.out.println("Employee Name: " + name);
        System.out.println("Birthday: " + birthday);
        System.out.println("Status: " + status);
        System.out.println("Address: " + address);
        System.out.println("Phone Number: " + phoneNumber);
        System.out.println("Position: " + position);
        System.out.println("Supervisor: " + supervisor);
        System.out.println("=====================================");
        System.out.println("           Contribution");
        System.out.println("=====================================");
        System.out.println("SSS: " + f.format(contributions[0]));
        System.out.println("Pagibig: " + f.format(contributions[1]));
        System.out.println("Philhealth: " + f.format(contributions[2]));
        System.out.println("=====================================");
        System.out.println("          Salary Details");
        System.out.println("=====================================");
        System.out.println("Basic Salary: " + f.format(basicSalary));
        System.out.println("Hourly Rate: " + f.format(hourlyRate));
        System.out.println("Overtime Pay: " + f.format(overtimeHours * hourlyRate * 1.25));
        System.out.println("Gross Salary: " + f.format(grossSalary));
        System.out.println("Rice Subsidy: " + f.format(riceSubsidy));
        System.out.println("Phone Allowance: " + f.format(phoneAllowance));
        System.out.println("Clothing Allowance: " + f.format(clothingAllowance));
        System.out.println("Withholding Tax: " + f.format(tax));
        System.out.println("Net Salary: " + f.format(netSalary));
        System.out.println("\n");
        
        System.out.println("=====================================");
        System.out.println("               Payslip");
        System.out.println("=====================================");
        System.out.println("Employee Name: " + name);
        System.out.println("Position: " + position);
        System.out.println("=====================================");
        System.out.println("             Contribution");
        System.out.println("=====================================");
        System.out.println("SSS: " + f.format(contributions[0]));
        System.out.println("Pagibig: " + f.format(contributions[1]));
        System.out.println("Philhealth: " + f.format(contributions[2]));
        System.out.println("=====================================");
        System.out.println("               Benefits");
        System.out.println("=====================================");
        System.out.println("Rice Subsidy: " + f.format(riceSubsidy));
        System.out.println("Phone Allowance: " + f.format(phoneAllowance));
        System.out.println("Clothing Allowance: " + f.format(clothingAllowance));
        System.out.println("=====================================");
        System.out.println("               Salary");
        System.out.println("=====================================");
        System.out.println("Salary Cutoff: 03/01/24 - 03/31/24");
        System.out.println("Basic Salary: " + f.format(basicSalary));
        System.out.println("Overtime Pay: " + f.format(overtimeHours * hourlyRate * 1.25));
        System.out.println("Gross Salary: " + f.format(grossSalary));
        System.out.println("Withholding Tax: " + f.format(tax));
        System.out.println("Net Salary: " + f.format(netSalary));
    }
}