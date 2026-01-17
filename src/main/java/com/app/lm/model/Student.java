package com.app.lm.model;

import com.app.lm.Enums.Department;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;

@Entity
@Table(name = "student")
public class Student {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int stdId;

    private String name;
    private int age;

    @Enumerated(EnumType.STRING)
    private Department department;

    private String moNo;

    @OneToOne(mappedBy = "student", cascade = CascadeType.ALL)
    @JsonIgnore
    private Card card;

    // getters & setters
    public int getStdId() { return stdId; }
    public void setStdId(int stdId) { this.stdId = stdId; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public int getAge() { return age; }
    public void setAge(int age) { this.age = age; }

    public Department getDepartment() { return department; }
    public void setDepartment(Department department) { this.department = department; }

    public String getMoNo() { return moNo; }
    public void setMoNo(String moNo) { this.moNo = moNo; }

    public Card getCard() { return card; }
    public void setCard(Card card) { this.card = card; }
}
