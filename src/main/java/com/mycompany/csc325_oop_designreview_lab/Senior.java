package com.mycompany.csc325_oop_designreview_lab;

// TODO 7: Senior is a new class that extends Student
// TODO 8: Senior enforces a minimum of 85 credits
// OCP: Student is never modified, Senior extends it
// LSP: Senior can substitute Student anywhere without breaking behavior
// Encapsulation: the 85 credit rule is enforced privately inside this class
public class Senior extends Student {

    // TODO 8: minimum credits constant = encapsulated, cannot be bypassed from outside
    private static final int MIN_CREDITS = 85;

    public Senior(String name, short age, int credits) {
        super(name, age, credits);
        validateCredits(credits); // enforce rule at construction time
    }

    // SRP: one private method owns the validation rule
    private void validateCredits(int credits) {
        if (credits < MIN_CREDITS) {
            throw new IllegalArgumentException(
                    "A Senior must have at least " + MIN_CREDITS + " credits. Provided: " + credits);
        }
    }

    @Override
    public void setCredits(int credits) {
        validateCredits(credits); // enforce rule on updates too
        super.setCredits(credits);
    }

    // TODO 11: toString for Senior =  polymorphism, overrides Student's version
    @Override
    public String toString() {
        return "Senior | Name: " + getName() + " | Age: " + getAge()
                + " | GPA: " + getGpa() + " | Credits: " + getCredits();
    }

    @Override
    public String describe() {
        return toString();
    }
}