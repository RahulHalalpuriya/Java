package com.example;

public class TestEmployee {
    public static void main(String[] args) {
        Employee emp = new Employee("Rahul", 20, 25000);

        System.out.println(emp.getEmployeeDetails());
        emp.setAge(22);
        System.out.println(emp.getEmployeeDetails());
    }
}
