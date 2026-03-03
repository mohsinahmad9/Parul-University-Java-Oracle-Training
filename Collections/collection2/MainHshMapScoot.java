/*Scott is  developing a program to manage student enrollments at a university. Each student can enroll in multiple courses, and each course has a certain number of credits. Your task is to create a program that reads a list of enrollments and calculates the total number of credits each student has enrolled in.
*/
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class MainHshMapScoot {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt(); // number of enrollments

        Map<String, Integer> creditMap = new HashMap<>();

        for (int i = 0; i < n; i++) {

            String studentId = sc.next();
            String courseId = sc.next();
            int credits = sc.nextInt();

            // Add credits to student's total
            creditMap.put(studentId,
                    creditMap.getOrDefault(studentId, 0) + credits);
        }

        // Print total credits per student
        for (Map.Entry<String, Integer> entry : creditMap.entrySet()) {
            System.out.println(entry.getKey() + " " + entry.getValue());
        }

        sc.close();
    }
}