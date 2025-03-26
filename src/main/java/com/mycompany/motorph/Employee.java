/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.motorph;

/**
 *
 * @author cherr
 */

import java.text.DecimalFormat;

// this stores all employee details

public class Employee {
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

    // Constructor (this initialize all the details for an employee)
    public Employee(int empNumber, String name, String birthday, String status, String address, 
                    String phoneNumber, String position, String supervisor, double hourlyRate, 
                    double basicSalary, double riceSubsidy, double phoneAllowance, 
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

    // Getter methods to access employee details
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

    // Calculate Gross Salary
    // Gross Salary = (Hourly Rate * Hours Worked) + Overtime Pay'
    // Overtime is paid at 1.25 times the hourly rate
    public double calculateGrossSalary(double hoursWorked, double overtimeHours) {
        double overtimePay = overtimeHours * this.hourlyRate * 1.25;
        return (this.hourlyRate * hoursWorked) + overtimePay;
    }

     // Calculate Deductions (SSS, Philhealth, Pag-ibig)
    public double calculateDeductions() {
        return this.contributions[0] + this.contributions[1] + this.contributions[2];
    }

    // Calculate Tax using tax bands and rates
   public double calculateTax(double grossSalary) {
         double tax = 0;
         double deductions = calculateDeductions();
 
         // Tax bands and rates based on taxable income (grossSalary - deductions)
         if (grossSalary - deductions >= 20833 && grossSalary - deductions < 33333) {
             tax = (grossSalary - deductions - 20833) * 0.2;
         } else if (grossSalary - deductions >= 33333 && grossSalary - deductions < 66667) {
             tax = ((grossSalary - deductions - 33333) * 0.25) + 2500;
         } else if (grossSalary - deductions >= 66667 && grossSalary - deductions < 166667) {
             tax = ((grossSalary - deductions - 66667) * 0.3) + 10833;
         } else if (grossSalary - deductions >= 166667 && grossSalary - deductions < 666667) {
             tax = ((grossSalary - deductions - 166667) * 0.32) + 40833.33;
         } else if (grossSalary - deductions >= 666667) {
             tax = ((grossSalary - deductions - 666667) * 0.35) + 200833.33;
         }
 
         return tax;
     }

    // Calculate Net Salary
    public double calculateNetSalary(double hoursWorked, double overtimeHours) {
        double grossSalary = calculateGrossSalary(hoursWorked, overtimeHours);
        double deductions = calculateDeductions();
        double tax = calculateTax(grossSalary);

        double netSalary = grossSalary - deductions - tax;

        if (netSalary < 0) {
            System.out.println("Warning: Net Salary is negative! Check deductions.");
            netSalary = 0; // Prevent negative net salary
        }

        return netSalary;
    }
    
    // Print Employee Details
    public void printEmployeeDetails(double netSalary, double hoursWorked, double overtimeHours) {
        DecimalFormat f = new DecimalFormat("0.00");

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
        System.out.println("Gross Salary: " + f.format(basicSalary + (overtimeHours * hourlyRate * 1.25)));
        System.out.println("Rice Subsidy: " + f.format(riceSubsidy));
        System.out.println("Phone Allowance: " + f.format(phoneAllowance));
        System.out.println("Clothing Allowance: " + f.format(clothingAllowance));
        System.out.println("Withholding Tax: " + f.format(0)); // Placeholder for tax
        System.out.println("Net Salary: " + f.format(netSalary));
        System.out.println();
        System.out.println();
        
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
        System.out.println("Gross Salary: " + f.format(basicSalary + (overtimeHours * hourlyRate * 1.25)));
        System.out.println("Withholding Tax: " + f.format(0)); // Placeholder for tax
        System.out.println("Net Salary: " + f.format(netSalary));
    }
}
