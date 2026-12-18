package com.test;

/**
 * Class University calculates and provides student results, including total marks,
 * percentage, pass/fail status, and grade.
 * 
 * @author Dell
 */
public class Univercity {
    
    private String sname;
    private int rno, m1, m2, m3, m4, m5;
    
    /**
     * Sets the student's roll number, name, and marks for five subjects.
     * 
     * @param rno   the roll number of the student
     * @param sname the name of the student
     * @param m1    marks in subject 1
     * @param m2    marks in subject 2
     * @param m3    marks in subject 3
     * @param m4    marks in subject 4
     * @param m5    marks in subject 5
     */
    public void setStudentDetails(int rno, String sname, int m1, int m2, int m3, int m4, int m5) {
        this.rno = rno;
        this.sname = sname;
        this.m1 = m1;
        this.m2 = m2;
        this.m3 = m3;
        this.m4 = m4;
        this.m5 = m5;
    }
    
    /**
     * Validates whether the entered marks fall within the valid range (0 to 100).
     * 
     * @return true if marks are valid, false otherwise
     */
    public boolean isValidMarks() {
        if (m1>=0 && m1<=100 || m2>=0 && m2<=100 || m3>=0 && m3<=100 || m4>=0 && m4<=100 || m5>=0 && m5<=100)
            return true;
        else
            return false;
    }
    
    /**
     * Checks whether the student has passed in all five subjects (minimum 40 marks each).
     * 
     * @return true if the student passes all subjects, false otherwise
     */
    public boolean isPassFailed() {
        if (m1>=40 && m2>=40 && m3>=40 && m4>=40 && m5>=40)
            return true;
        else
            return false;
    }
    
    /**
     * Calculates the sum of marks across all five subjects.
     * 
     * @return the total marks obtained
     */
    public int getTotal() {
        int total = m1+m2+m3+m4+m5;
        return total;
    }
    
    /**
     * Calculates the overall percentage based on total marks.
     * 
     * @return the percentage scored by the student
     */
    public double getPercentage() {
        double per = (getTotal())/5.0;
        return per;
    }
    
    /**
     * Determines the student's grade based on their overall percentage.
     * 
     * @return the grade as a String ("A", "B", "C", "D", "Pass", or null)
     */
    public String getGrade() {
        String grade = null;
        double per = getPercentage();
        if (per>=90) {
            grade = "A";
        }
        else if (per>=80) {
            grade = "B";
        }
        else if (per>=70) {
            grade = "C";
        }
        else if (per>=60) {
            grade = "D";
        }
        else if (per>=50) {
            grade = "Pass";
        }
        return grade;
    }
    
    /**
     * Displays the student's name and roll number on the console.
     */
    public void display() {
        System.out.println("Student name: "+sname);
        System.out.println("Student rollNo: "+rno);
    }
}

/**
 * Class Result extends University to evaluate and print the complete result card
 * of a student after validating their marks.
 */
class Result extends Univercity {
    
    /**
     * Validates the student's marks and prints the final pass/fail status,
     * grade, total marks, and percentage.
     */
    public void getResult() {
        if (isValidMarks()) {
            System.out.println("!!!STUDENT RESULT!!!");
            if (isPassFailed()) {
                display();
                System.out.println("Result: Pass \t\t Student Total Grade: "+getGrade());
                System.out.println("Student Total marks: "+getTotal());
                System.out.println("Student Total percentage: "+getPercentage());
            } 
            else {
                System.out.println("Result: Failed \t\t Grade: Null");
                System.out.println("Student Total marks: "+getTotal());
                System.out.println("Student Total percentage: "+getPercentage());
            }
        }
        else
            System.out.println("Check Marks, and enter valid marks");
    }
}
