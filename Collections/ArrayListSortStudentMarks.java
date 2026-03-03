/*
Create a class Student with the following private attributes.
rno, mark1, mark2,mark3 as integer
name as String
avg as Double
Included appropriate getters/setters, also include constructors. And override the toString method to print details of the Student object. Include a method to calculate the average.

Create a main class ArrayListSort and get roll number, name, and marks of 3 subjects from the user using ArrayList and calculate average. Sort the students based on average and display.

Format: "%-20s%-20s%-20s".

Input format :
Number of students(N) in first-line as integer

Roll Number, Name, Marks of 3 subjects for N students as shown in sample input
*/
public class Student {

    private int rno;
    private int mark1;
    private int mark2;
    private int mark3;
    private String name;
    private Double avg;

    // Default constructor
    public Student() {
    }

    // Parameterized constructor
    public Student(int rno, String name, int mark1, int mark2, int mark3) {
        this.rno = rno;
        this.name = name;
        this.mark1 = mark1;
        this.mark2 = mark2;
        this.mark3 = mark3;
        calculateAverage();
    }

    // Getters and Setters
    public int getRno() {
        return rno;
    }

    public void setRno(int rno) {
        this.rno = rno;
    }

    public int getMark1() {
        return mark1;
    }

    public void setMark1(int mark1) {
        this.mark1 = mark1;
    }

    public int getMark2() {
        return mark2;
    }

    public void setMark2(int mark2) {
        this.mark2 = mark2;
    }

    public int getMark3() {
        return mark3;
    }

    public void setMark3(int mark3) {
        this.mark3 = mark3;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Double getAvg() {
        return avg;
    }

    public void setAvg(Double avg) {
        this.avg = avg;
    }

    // Method to calculate average
    public void calculateAverage() {
        this.avg = (mark1 + mark2 + mark3) / 3.0;
    }

    // toString method for formatted output
    @Override
    public String toString() {
        return String.format("%-20d%-20s%-20.2f", rno, name, avg);
    }
}
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Scanner;

public class ArrayListSortStudentMarks {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt(); // number of students

        ArrayList<Student> list = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            int rno = sc.nextInt();
            sc.nextLine(); // consume newline
            String name = sc.nextLine();
            int m1 = sc.nextInt();
            int m2 = sc.nextInt();
            int m3 = sc.nextInt();

            Student s = new Student(rno, name, m1, m2, m3);
            list.add(s);
        }

        // Sort students based on average
        Collections.sort(list, new Comparator<Student>() {
            @Override
            public int compare(Student s1, Student s2) {
                return s1.getAvg().compareTo(s2.getAvg());
            }
        });

        // Print header
        System.out.printf("%-20s%-20s%-20s\n", "Roll Number", "Name", "Average");

        // Print students
        for (Student s : list) {
            System.out.println(s);
        }

        sc.close();
    }
}