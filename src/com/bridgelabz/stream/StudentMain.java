package com.bridgelabz.stream;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class StudentMain {
    public static void main(String[] args) {
        List<Student> studentList=new ArrayList<>();

        studentList.add(new Student(1,"Anni",90));
        studentList.add(new Student(2, "Khushi", 85));
        studentList.add(new Student(3, "Ravi", 78));
        studentList.add(new Student(4, "Nitasha", 92));
        studentList.add(new Student(5, "Aman", 67));
        studentList.add(new Student(6, "Sakshi", 88));

        System.out.println("Before sorting");
        //studentList.forEach(System.out::println ); //using method reference
        studentList.forEach(student -> System.out.println(student)); // using lembda expression

        System.out.println("Sort by roll no:");
        List<Student> list=sortedByRolNo(studentList);
        list.stream().forEach(student -> System.out.println(student));

        System.out.println("Sort by Name");
        List<Student> list1=sortedByName(studentList);
        list1.stream().forEach(System.out::println);

        System.out.println("Sort by Marks:");
        List<Student> list2=sortedByMarks(studentList);
        list2.stream().forEach(System.out::println);



    }

    private static List<Student> sortedByMarks(List<Student> studentList) {
        return studentList.stream()
                .sorted((student1, student2) -> Double.compare(student1.studentMarks, student2.studentMarks))
                .collect(Collectors.toList());
    }


    private static List<Student> sortedByName(List<Student> studentList) {
        return studentList.stream()
                .sorted((student1, student2) -> student1.studentName.compareTo(student2.studentName))
                .collect(Collectors.toList());
    }

    private static List<Student> sortedByRolNo(List<Student> studentList) {
        return studentList.stream()
                .sorted((student1, student2) -> Integer.compare(student1.studentRollNo, student2.studentRollNo))
                .collect(Collectors.toList());
    }

}
