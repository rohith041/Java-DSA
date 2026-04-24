package Own;

// java program for user exception
import java.util.Scanner;

class InvalidAgeException extends Exception    //step1
{
	InvalidAgeException(String msg)
	{
		System.out.println(msg);
	}
}

public class UserDefinedExceptionEx 
{
	public static void main(String a[]) throws InvalidAgeException  //step2
	{
		//Declaration part
		int age;
		
		//Input part
		Scanner sc=new Scanner(System.in);
		System.out.println("Please enter age:");
		age=sc.nextInt();
		
		//Processing Part
		if(age<18)
		{
	throw new InvalidAgeException("You are not illigibale for voting"); //step3
		}
		else
		{
			System.out.println("You are illigible for vote...!");
		}
	}
}

