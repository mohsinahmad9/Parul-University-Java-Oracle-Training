Max is developing an application for a sports league to keep track of player scores. Each player has a unique identifier, and every game result contains the player identifier and the score they achieved in that game. Your task is to create a program that reads a list of game results and prints each player identifier along with their total score.

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class MainHashmapMax {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt(); // number of game results

        Map<String, Integer> scoreMap = new HashMap<>();

        for (int i = 0; i < n; i++) {

            String playerId = sc.next();
            int score = sc.nextInt();

            // Add score to existing total
            scoreMap.put(playerId,
                    scoreMap.getOrDefault(playerId, 0) + score);
        }

        // Print total scores
        for (Map.Entry<String, Integer> entry : scoreMap.entrySet()) {
            System.out.println(entry.getKey() + " " + entry.getValue());
        }
		
        sc.close();
    }
}