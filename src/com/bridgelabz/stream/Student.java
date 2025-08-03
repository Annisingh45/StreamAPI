package com.bridgelabz.stream;

public class Student {
    public int studentRollNo;
    public String studentName;
   public double studentMarks;

    public Student(int studentRollNo, String studentName, double studentMarks) {
        this.studentRollNo = studentRollNo;
        this.studentName = studentName;
        this.studentMarks = studentMarks;
    }

    @Override
    public String toString() {
        return " Student {" +
                "studentRollNo=" + studentRollNo +
                ", studentName='" + studentName + '\'' +
                ", studentMarks=" + studentMarks +
                '}';
    }
}
