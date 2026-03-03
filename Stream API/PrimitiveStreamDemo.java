import java.util.stream.IntStream;
import java.util.stream.LongStream;
import java.util.stream.DoubleStream;

public class PrimitiveStreamDemo {
    public static void main(String[] args) {
        //IntStream.range(1, 5).forEach(System.out::println);
        //LongStream.range(1, 5).forEach(System.out::println);
       
        LongStream.range(1, 5).asDoubleStream().forEach(System.out::println);
       
    }
}