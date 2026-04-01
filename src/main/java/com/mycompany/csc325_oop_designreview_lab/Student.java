/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.csc325_oop_designreview_lab;

/**
 *
 * @author MoaathAlrajab
 */

// TODO 1: Student extends Human (inheritance)
// TODO 2: implementing abstract methods from Human fixes the resulting errors
// SRP: Student only handles student-specific data — address, GPA, credits
// OCP: Human is never modified, Student extends it
// LSP: Student fully satisfies Human's contract
public class Student extends Human implements Describable, GpaManager {

    // TODO 4: encapsulation: all fields private, accessible only through setters & getters
    private String address;  // address field owned by Student since Human.address is private
    private double gpa;      // TODO 3: GPA field
    private int credits;

    // TODO 6: constructor calls super(name, age), this is required since Human has no no-arg constructor
    public Student(String name, short age, int credits) {
        super(name, age);
        this.address = "Unknown";
        this.gpa = 0.0;
        this.credits = credits;
    }

    // TODO 2: implements Human's abstract methods
    @Override
    public String getAddress() { return address; }

    @Override
    public void setAddress(String address) { this.address = address; }

    // TODO 3: GPA getter and setter (satisfies GpaManager interface)
    @Override
    public double getGpa() { return gpa; }

    @Override
    public void setGpa(double gpa) { this.gpa = gpa; }

    public int getCredits() { return credits; }
    public void setCredits(int credits) { this.credits = credits; }

    // TODO 9: toString for Student
    @Override
    public String toString() {
        return "Student | Name: " + getName() + " | Age: " + getAge()
                + " | GPA: " + gpa + " | Credits: " + credits;
    }

    // satisfies Describable interface (ISP)
    @Override
    public String describe() {
        return toString();
    }
}