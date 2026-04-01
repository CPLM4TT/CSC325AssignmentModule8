package com.mycompany.csc325_oop_designreview_lab;

// TODO 7: Freshman is a new class that extends Student
// OCP: Student is never modified, Freshman extends it to add its own behavior
// LSP: Freshman can substitute Student anywhere without breaking behavior
public class Freshman extends Student {

    public Freshman(String name, short age, int credits) {
        super(name, age, credits);
    }

    // TODO 10: toString for Freshman = polymorphism, overrides Student's version
    @Override
    public String toString() {
        return "Freshman | Name: " + getName() + " | Age: " + getAge()
                + " | GPA: " + getGpa() + " | Credits: " + getCredits();
    }

    @Override
    public String describe() {
        return toString();
    }
}