/*We have already seen a problem in the list of lists. So let's try to use it in our application. While the users try to book the tickets for the events they should know the count of remaining tickets. Let's create a list of 5 days of the week each has a list of the count of remaining tickets for 4 shows. List<List<Integer>> is the general format and for the problem, dayList<showList<count>>, ie., store the count of ticket available for each show of a day in a list and then place these lists for each day of a week inside another list.

The maximum number of tickets for a show is 100. So after getting the bulk booked tickets from the user, subtract and store the remaining count of tickets for the whole week in this list of lists. Create a driver class Main and use the main method to get the count of already booked tickets and create a list of the list to store the remaining count.

Note: Input format is (show1,show2,show3,show4) for each day. And enter day to know remaining ticket count for the day.
*/
import java.util.*;

public class MainThreadTicket {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        List<List<Integer>> weekList = new ArrayList<>();

        int maxTickets = 100;

        System.out.println("Enter booked tickets for 5 days (format: s1,s2,s3,s4)");

        for (int i = 0; i < 5; i++) {

            System.out.print("Day " + (i + 1) + ": ");
            String input = sc.nextLine();

            String[] bookedArray = input.split(",");

            List<Integer> dayList = new ArrayList<>();

            for (int j = 0; j < 4; j++) {

                int booked = Integer.parseInt(bookedArray[j].trim());

                int remaining = maxTickets - booked;

                dayList.add(remaining);
            }

            weekList.add(dayList);
        }

        // Ask user for day to display remaining tickets
        System.out.print("\nEnter day number (1-5) to see remaining tickets: ");
        int dayChoice = sc.nextInt();

        if (dayChoice >= 1 && dayChoice <= 5) {

            List<Integer> selectedDay = weekList.get(dayChoice - 1);

            System.out.println("Remaining tickets for Day " + dayChoice + ":");

            for (int i = 0; i < selectedDay.size(); i++) {
                System.out.println("Show " + (i + 1) + ": " + selectedDay.get(i));
            }

        } else {
            System.out.println("Invalid Day!");
        }

        sc.close();
    }
}