import java.util.*;
import java.util.stream.*;

public class MediumFlatMaptoIntExample {
    public static void main(String[] args) {

        List<List<Integer>> list = List.of(
                List.of(1,2,3),
                List.of(4,5),
                List.of(6,7)
        );

        int sum = list.stream()
                .flatMapToInt(innerList ->
                        innerList.stream().mapToInt(Integer::intValue)
                )
                .filter(n -> n % 2 == 0)
                .sum();

        System.out.println("Even Sum: " + sum);
    }
}