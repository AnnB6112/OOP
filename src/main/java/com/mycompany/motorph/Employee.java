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
    public double calculateDeductions() {
        return contributions[0] + contributions[1] + contributions[2]; // Weekly
    }

    // calculate the tax based on monthly gross salary after deductions
    public double calculateTax(double weeklyGross) {
        double monthlyGross = weeklyGross * 4; // this convert weekly gross salary to monthly gross salary
        double monthlyDeductions = calculateDeductions() * 4; 
        double taxableIncome = monthlyGross - monthlyDeductions; // substract decutions from gross income
        double monthlyTax = 0;

        if (taxableIncome > TAX_FREE) {
            for (int i = 0; i < BRACKETS.length; i++) {
                if (taxableIncome < BRACKETS[i]) {
                    // calculate the text based on the bracklet the income falls under
                    monthlyTax = BASE_TAX[i] + 
                               (taxableIncome - (i == 0 ? TAX_FREE : BRACKETS[i-1])) * RATES[i];
                    break;
                }
            }
            // if income exceeds the last bracket, calculate tax for the remaining income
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
        double net = gross - tax - deductions; // final net salary after deductions and tax
        return net < 0 ? 0 : net; // prevent negative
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