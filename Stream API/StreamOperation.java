import java.util.*;
import java.util.stream.*;
public class StreamOperation
{
	public static void main(String[] jack)
	{
		List<Integer> nums = Arrays.asList(2,3,9);
		//nums.stream().filter(n-> n > 25).forEach(System.out::println);
		//nums.stream().map(n-> n * 2).forEach(System.out::println);
		//nums.stream().distinct().forEach(System.out::println);
		//nums.stream().sorted().forEach(System.out::println);
		
		/*nums.stream()
		.filter(n-> n%2==0)
		.map(n-> n+1)
		.distinct()
		.sorted()
		.forEach(System.out::println);*/
		
		System.out.print(nums.stream().reduce(0,(a,b)-> a+b));
	}
}