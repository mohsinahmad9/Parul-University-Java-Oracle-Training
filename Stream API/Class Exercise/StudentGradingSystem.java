/*CBSE is developing a student grading system that manages student records. Each student record contains the student’s name and a list of their exam scores.
Write a Java program that performs the following tasks:

1. Define a class called Student with the following attributes:

name (String) – the name of the student
scores (List<Integer>) – a list of exam scores of the student
2. Read multiple student records from the input.

3. Write a method called calculateAverageScore() that takes a list of Student objects as input and calculates the average score for each student.

4. Use the Stream API to implement the calculation of average scores.

5. Display the average score for each student to the console, formatted up to one decimal place
Your task is to write the code that implements the above requirements using the Stream API.

*/
import java.util.*;
import java.util.stream.*;

class Student {

    private String name;
    private List<Integer> scores;

    public Student(String name, List<Integer> scores) {
        this.name = name;
        this.scores = scores;
    }

    public String getName() {
        return name;
    }

    public List<Integer> getScores() {
        return scores;
    }
}

public class StudentGradingSystem {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter number of students: ");
        int count = Integer.parseInt(scanner.nextLine());

        List<Student> students = new ArrayList<>();

        for (int i = 0; i < count; i++) {

            System.out.println("Enter student name:");
            String name = scanner.nextLine();

            System.out.println("Enter scores separated by space:");
            List<Integer> scores = Arrays.stream(scanner.nextLine().split("\\s+"))
                                         .map(Integer::parseInt)
                                         .collect(Collectors.toList());

            students.add(new Student(name, scores));
        }

        calculateAverageScore(students);

        scanner.close();
    }

    public static void calculateAverageScore(List<Student> students) {

        students.stream()
                .forEach(student -> {

                    double average = student.getScores()
                                            .stream()
                                            .mapToInt(Integer::intValue)
                                            .average()
                                            .orElse(0.0);

                    System.out.printf("%s - Average Score: %.1f%n",
                                      student.getName(), average);
                });
    }
}