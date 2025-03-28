/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.motorph;

/**
 *
 * @author cherr
 */

import java.text.DecimalFormat;
import java.time.LocalDate;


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
               double clothingAllowance) {  // Removed contributions parameter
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
    
    
    private String getCurrentPayPeriod() {
    java.time.LocalDate today = java.time.LocalDate.now();
    int year = today.getYear();
    int month = today.getMonthValue();
    
    return (today.getDayOfMonth() <= 15) 
        ? String.format("%02d/01/%02d - %02d/15/%02d", month, year % 100, month, year % 100)
        : String.format("%02d/16/%02d - %02d/%02d/%02d", 
            month, year % 100, month, today.lengthOfMonth(), year % 100);
}
    
    // Salary Calculations
    public double calculateGrossSalary(double hoursWorked, double overtimeHours) {
        return (hoursWorked * hourlyRate) + (overtimeHours * hourlyRate * 1.25);
    }

    // calculate total deductions 
    public double calculateSSS() {
    double monthlySalary = basicSalary;
    if (monthlySalary < 3250) return 135.0; // Monthly contribution for lower bound
    if (monthlySalary > 24750) return 1125.0; // Max monthly
    
    double lowerBound = 3250;
    for (int i = 0; i < 40; i++) {
        double upperBound = lowerBound + 500;
        if (monthlySalary <= upperBound) {
            return (135 + (i * 22.5)); // monthly contribution
        }
        lowerBound = upperBound;
    }
    return 0;
}

    public double calculatePhilhealth() {
    double premium = basicSalary * 0.03;
    premium = Math.max(premium, 300);  // Minimum
    premium = Math.min(premium, 1800); // Maximum
    return premium;
}

    public double calculatePagibig() {
    // Calculate monthly contribution (2% for salary > 1,500)
    double monthlyContribution = (basicSalary > 1500) ? 
        basicSalary * 0.02 : 
        basicSalary * 0.01;
    monthlyContribution = Math.min(monthlyContribution, 100);
    return monthlyContribution; 
}

    // Method to calculate total deductions (SSS + Philhealth + Pagibig)
    public double calculateDeductions() {
        return calculateSSS() + calculatePhilhealth() + calculatePagibig();
    }

    // Tax calculation
    public double calculateTax(double weeklyGross) {
        double monthlyGross = weeklyGross * 4;
        double monthlyDeductions = (calculateSSS() + calculatePhilhealth() + calculatePagibig()) * 2; // semi monthly to monthly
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
        System.out.println("SSS: " + f.format(calculateSSS()));
        System.out.println("Pagibig: " + f.format(calculatePagibig()));
        System.out.println("Philhealth: " + f.format(calculatePhilhealth()));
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
        System.out.println("SSS: " + f.format(calculateSSS()));
        System.out.println("Pagibig: " + f.format(calculatePagibig()));
        System.out.println("Philhealth: " + f.format(calculatePhilhealth()));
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
        System.out.println("Pay Period: " + getCurrentPayPeriod());
        System.out.println("Basic Salary: " + f.format(basicSalary));
        System.out.println("Overtime Pay: " + f.format(overtimeHours * hourlyRate * 1.25));
        System.out.println("Gross Salary: " + f.format(grossSalary));
        System.out.println("Withholding Tax: " + f.format(tax));
        System.out.println("Net Salary: " + f.format(netSalary));
    }
}