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
    //private double[] contributions; // SSS, Philhealth, Pag-ibig, etc.
    

    // constructor to initialize employee object with all necessary details
    public Employee(int empNumber, String name, String birthday, String status,
               String address, String phoneNumber, String position,
               String supervisor, double hourlyRate, double basicSalary,
               double riceSubsidy, double phoneAllowance,
               double clothingAllowance) {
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
        //this.contributions = contributions;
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
    //public double[] getContributions() { return contributions; }
    
    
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
    double premium = basicSalary * 0.03; // Full premium (3%)
    premium = Math.max(premium, 300); // Minimum premium (300)
    premium = Math.min(premium, 1800); // Maximum premium (1,800)
    return premium / 2; // Employee pays 50%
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
    private static final double TAX_FREE = 20833;
    private static final double[] BRACKETS = {33333, 66667, 166667, 666667};
    private static final double[] BASE_TAX = {0, 2500, 10833, 40833.33, 200833.33};
    private static final double[] RATES = {0.20, 0.25, 0.30, 0.32, 0.35};

    public double calculateTax(double monthlyGross) {
        double monthlyDeductions = calculateDeductions();
        double taxableIncome = monthlyGross - monthlyDeductions;
        double monthlyTax = 0;

        if (taxableIncome > TAX_FREE) {
            if (taxableIncome <= 33333) {
                monthlyTax = (taxableIncome - TAX_FREE) * 0.20;
            } 
            else if (taxableIncome <= 66667) {
                monthlyTax = 2500 + (taxableIncome - 33333) * 0.25;
            } 
            else if (taxableIncome <= 166667) {
                monthlyTax = 10833 + (taxableIncome - 66667) * 0.30;
            } 
            else if (taxableIncome <= 666667) {
                monthlyTax = 40833.33 + (taxableIncome - 166667) * 0.32;
            } 
            else {
                monthlyTax = 200833.33 + (taxableIncome - 666667) * 0.35;
            }
        }
        return monthlyTax / 4; // For weekly tax
    }

            public double calculateNetSalary(double hoursWorked, double overtimeHours) {
                double gross = calculateGrossSalary(hoursWorked, overtimeHours);
                double tax = calculateTax(gross);
                double deductions = calculateDeductions();
                double net = gross - tax - deductions;
                return net < 0 ? 0 : net;
            }

                public void printEmployeeDetails() {
            DecimalFormat df = new DecimalFormat("#,##0.00");
            System.out.println("\n=====================================");
            System.out.println("          EMPLOYEE INFORMATION");
            System.out.println("=====================================");
            System.out.println("Name: " + this.name);
            System.out.println("Birthday: " + this.birthday);
            System.out.println("Address: " + this.address);
            System.out.println("Phone: " + this.phoneNumber);
            System.out.println("Status: " + this.status);
            System.out.println("Position: " + this.position);
            System.out.println("Supervisor: " + this.supervisor);
            System.out.println("=====================================");

            System.out.println("\n=====================================");
            System.out.println("          SALARY & ALLOWANCES");
            System.out.println("=====================================");
            System.out.println("Basic Salary: " + df.format(this.basicSalary));
            System.out.println("Monthly Gross Salary: " + df.format(this.basicSalary + this.riceSubsidy + this.phoneAllowance + this.clothingAllowance) + 
            " (Basic Salary + Allowances)");
            System.out.println("Hourly Rate: " + df.format(this.hourlyRate));
            System.out.println("Rice Subsidy: " + df.format(this.riceSubsidy));
            System.out.println("Phone Allowance: " + df.format(this.phoneAllowance));
            System.out.println("Clothing Allowance: " + df.format(this.clothingAllowance));
            System.out.println("=====================================");
        }

                public void printPayrollSummary(int weekNumber, double regularHours, 
                              double overtimeHours, double lateMinutes) {
        DecimalFormat df = new DecimalFormat("#,##0.00");
        double monthlyGross = basicSalary + riceSubsidy + phoneAllowance + clothingAllowance;
        double weeklyGross = calculateGrossSalary(regularHours, overtimeHours);
        double weeklyTax = calculateTax(monthlyGross) / 4;
        double weeklyDeductions = (weekNumber == 4) ? calculateDeductions() / 4 : 0;
        double lateDeduction = Math.max(0, lateMinutes - 10) * hourlyRate / 60;
        double netPay = weeklyGross - weeklyTax - weeklyDeductions - lateDeduction;

        System.out.println("\n=====================================");
        System.out.println("          PAYROLL SUMMARY (Week " + weekNumber + ")");
        System.out.println("=====================================");
        System.out.println("Pay Period: " + getCurrentPayPeriod());

        // Allowance Display
        System.out.println("-------------------------------------");
        System.out.println("ALLOWANCES (Weekly):");
        System.out.println("  Rice Subsidy: " + df.format(riceSubsidy / 4));
        System.out.println("  Phone Allowance: " + df.format(phoneAllowance / 4));
        System.out.println("  Clothing Allowance: " + df.format(clothingAllowance / 4));
        System.out.println("-------------------------------------");

        // Payroll calculations
        System.out.println("WEEKLY CALCULATION:");
        System.out.println("  Regular Hours: " + regularHours + " @ " + df.format(hourlyRate) + "/hr");
        System.out.println("  Overtime Hours: " + overtimeHours + " @ " + df.format(hourlyRate * 1.25) + "/hr");
        System.out.println("  Late Minutes: " + lateMinutes + " (after 10min grace)");
        System.out.println("  -------------------------------------");
        System.out.println("  Weekly Gross Pay: " + df.format(weeklyGross));
        System.out.println("-------------------------------------");

        // Deductions 
        System.out.println("DEDUCTIONS:");
        System.out.println("  Tax: " + df.format(weeklyTax));
        if (weekNumber == 4) {
            System.out.println("  SSS: " + df.format(calculateSSS() / 4));
            System.out.println("  PhilHealth: " + df.format(calculatePhilhealth() / 4));
            System.out.println("  Pag-IBIG: " + df.format(calculatePagibig() / 4));
        }
        System.out.println("  Late Deduction: " + df.format(lateDeduction));
        System.out.println("  -------------------------------------");
        System.out.println("  Total Deductions: " + df.format(weeklyTax + weeklyDeductions + lateDeduction));
        System.out.println("-------------------------------------");
        System.out.println("NET PAY: " + df.format(netPay));
        System.out.println("=====================================");
    }
}