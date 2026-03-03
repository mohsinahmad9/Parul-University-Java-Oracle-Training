import java.util.*;
import java.util.stream.*;

public class EasyExample {
    public static void main(String[] args) {

        List<String> list = List.of("10 20", "30 40");

        int sum = list.stream()
                .flatMapToInt(str ->
                        Arrays.stream(str.split("\\s+"))
                              .mapToInt(Integer::parseInt)
                )
                .sum();

        System.out.println("Total Sum: " + sum);
    }
}