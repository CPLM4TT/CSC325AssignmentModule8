package com.mycompany.csc325_oop_designreview_lab;

// ISP = GPA concerns are separate from Human so Human isn't clogged with student-specific logic
public interface GpaManager {
    double getGpa();
    void setGpa(double gpa);
}