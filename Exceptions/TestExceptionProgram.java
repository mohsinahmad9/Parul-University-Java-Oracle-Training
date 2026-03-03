import java.util.Scanner;
import java.util.*;
class TestExceptionProgram
{
	public static void main(String[] args)
	{
		int num1;
		String name;
		int arr[] = {65,56,76};
		int result;
		//BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		Scanner scan = new Scanner(System.in);
		System.out.println("Enter any number : ");
		try{
			num1 = scan.nextInt();
			System.out.println(num1);
			result = arr[num1];
			System.out.println(result);
			result = 50/num1;
			System.out.println(result);
		}
		catch(ArithmeticException ame)
		{
			System.out.println("Divide By Zero Error Occured");
		}
		catch(InputMismatchException ime)
		{
			System.out.println("Input Mismatched Error Occured");
		}
		catch(ArrayIndexOutOfBoundsException arre)
		{
			System.out.println("Index array Error Occured");
		}
		catch(Exception e)
		{
			System.out.println("Error Occured");
		}
		finally
		{
			System.out.println("Program Ends here....");
		}
	}
}