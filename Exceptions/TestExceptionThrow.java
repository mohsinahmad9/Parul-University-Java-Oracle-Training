import java.util.Scanner;
import java.util.*;
class AgeIsNotValidException extends Exception
{
	public AgeIsNotValidException()
	{
		
	}
	public AgeIsNotValidException(String msg)
	{
		super(msg);
	}
}
class VoteApp
{
	public void checkAge(int age) throws AgeIsNotValidException
	{
		
		if(age>=18)
		{
			System.out.println("Welcome, You can Vote");
		}
		else
		{
			throw new AgeIsNotValidException("Age galat hai");
		
		}
	}
}
class TestExceptionThrow
{
	public static void main(String[] args)
	{
		VoteApp vp = new VoteApp();
		Scanner scan = new Scanner(System.in);
		System.out.print("Enter your Age : ");
		int age  = scan.nextInt();
		try
		{
			vp.checkAge(age);
		}
		catch(Exception ex)
		{
			System.out.println(ex);
		}
		System.out.print("Program Ends Here....");
	}
}