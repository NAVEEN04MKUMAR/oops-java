package com.naveen.oop.solid.srp;

/** Presentation only: prints a report. */
public class ReportPrinter {

    public void printReport(Student student, String grade) {
        System.out.println("student report");
        System.out.println("  name:  " + student.getName());
        System.out.println("  marks: " + student.getMarks());
        System.out.println("  grade: " + grade);
    }
}
