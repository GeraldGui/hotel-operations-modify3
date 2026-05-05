package com.pluralsight;

import java.time.Duration;
import java.time.LocalDate;
import java.time.LocalDateTime;

public class Employee {
    private int employeeId;
    private String name;
    private String department;
    private double payRate;
    private double hoursWorked;
    private double startTime;
    private LocalDateTime timeNow = LocalDateTime.now();
    private LocalDateTime startingTime;

    public Employee(int employeeId, String name, String department, double payRate, double hoursWorked) {
        this.employeeId = employeeId;
        this.name = name;
        this.department = department;
        this.payRate = payRate;
        this.hoursWorked = hoursWorked;
    }

    public int getEmployeeId() {
        return employeeId;
    }

    public String getName() {
        return name;
    }

    public String getDepartment() {
        return department;
    }

    public double getPayRate() {
        return payRate;
    }

    public double getHoursWorked() {
        return hoursWorked;
    }

    public double getTotalPay() {
        if (hoursWorked <= 40) {
            return hoursWorked * payRate;
        } else {
            return (40 * payRate) + ((hoursWorked - 40) * (payRate * 1.5));
        }
    }

/*    public double getTotalPay() {
        return (getRegularHours() * payRate) + (getOvertimeHours() * payRate * 1.5);
    }*/


    public double getRegularHours() {
        if (hoursWorked <= 40) {
            return hoursWorked;
        } else {
            return 40;
        }
    }

    public double getOvertimeHours() {
        if (hoursWorked > 40) {
            return hoursWorked - 40;
        } else {
            return 0;
        }
    }

    public void punchIn(double time) {
        startTime = time;
    }

    public void punchOut(double time) {
        time -= startTime;
        time = Math.abs(time);
        hoursWorked += time;
    }

    public void punchTimeCard(double startTime, double time) {
        time -= startTime;
        time = Math.abs(time);
        hoursWorked += time;
        startTime = 0;
    }

    public void punchIn() {
         startingTime = timeNow;
    }

    public void punchOut() {
        startTime = Duration.between(startingTime, timeNow).toHours();
        hoursWorked += startTime;

        startTime = 0;
    }
}