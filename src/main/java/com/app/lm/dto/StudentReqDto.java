package com.app.lm.dto;

import com.app.lm.Enums.Department;

public class StudentReqDto {

    private String name;
    private int age;
    private Department department;
    private String moNo;

    // getters & setters
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public int getAge() { return age; }
    public void setAge(int age) { this.age = age; }

    public Department getDepartment() { return department; }
    public void setDepartment(Department department) { this.department = department; }

    public String getMoNo() { return moNo; }
    public void setMoNo(String moNo) { this.moNo = moNo; }
}
