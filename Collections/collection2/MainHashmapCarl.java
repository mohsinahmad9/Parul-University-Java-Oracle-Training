Carl is working on a system that tracks student grades. Each student has a unique identifier and a grade. Your task is to create a program that reads a list of student grades and prints each student identifier along with their grade.

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class MainHashmapCarl {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();  // number of students
        Map<String, String> gradeMap = new HashMap<>();
        for (int i = 0; i < n; i++) {

            String studentId = sc.next();
            String grade = sc.next();

            gradeMap.put(studentId, grade);
        }
        // Print student ID and grade
        for (Map.Entry<String, String> entry : gradeMap.entrySet()) {
            System.out.println(entry.getKey() + " " + entry.getValue());
        }
        sc.close();
    }
}