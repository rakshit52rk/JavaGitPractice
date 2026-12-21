package com.rakshit.javagitpractice.encapsulation;
// encapsulation
public class EmployeeManagement {
    public static void main(String [] args){
        employeeProfile p= new employeeProfile();
        p.setEmployeeId(1);
        p.setEmployeeName(" Rakshit ");
        p.setEmail(" rakshitkaushik@gmail.com ");
        p.setSalary(27500);
        System.out.println("Employee Details : ");
        System.out.println("EmployeeId : "+ p.getEmployeeId());
        System.out.println("Employee Name : " + p.getemployeeName());
        System.out.println("email : "+ p.getEmail());
        System.out.println("Salary : "+ p.getSalary());
    }
}
