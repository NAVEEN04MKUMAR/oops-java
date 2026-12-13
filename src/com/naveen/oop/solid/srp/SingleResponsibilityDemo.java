package com.naveen.oop.solid.srp;

/**
 * <b>S - Single Responsibility Principle.</b>
 *
 * <p>"A class should have only one reason to change." Reading input, calculating the grade
 * and printing the report are three separate concerns, so they live in three classes:
 * {@link Student} (data), {@link GradeCalculator} (rules) and {@link ReportPrinter}
 * (output). Changing the grading scale never touches the printing code, and vice versa.
 *
 * <p>Usage: {@code java ... SingleResponsibilityDemo [name marks]}. Without arguments,
 * sample students are used.
 */
public class SingleResponsibilityDemo {

    public static void main(String[] args) {
        Student[] students;
        if (args.length == 2) {
            students = new Student[] {new Student(args[0], Integer.parseInt(args[1]))};
        } else {
            students = new Student[] {new Student("Alice", 92), new Student("Bob", 68)};
        }

        ReportPrinter printer = new ReportPrinter();
        for (Student s : students) {
            printer.printReport(s, GradeCalculator.calculateGrade(s));
        }
    }
}
