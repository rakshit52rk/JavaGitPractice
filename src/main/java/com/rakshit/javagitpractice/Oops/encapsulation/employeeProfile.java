package com.rakshit.javagitpractice.encapsulation;

public class employeeProfile {
    private int employeeId;
    private String employeeName;
    private String email;
    private int salary;

    public void setEmployeeId(int employeeId) {
        this.employeeId=employeeId;
    }
    public void setEmployeeName(String employeeName){
        this.employeeName=employeeName;
    }
    public void setEmail(String email){
        this.email=email;
    }
    public void setSalary(int salary){
        this.salary=salary;
    }
    public int getEmployeeId(){
        return employeeId;
    }
    public String getemployeeName(){
        return employeeName;
    }
    public String getEmail(){
        return email;
    }
    public int getSalary(){
        return salary;
    }
}