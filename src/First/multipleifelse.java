package First;

import java.util.Scanner;

public class multipleifelse {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Scanner sc= new Scanner(System.in);
		System.out.println("Enter the number:");
		int a=sc.nextInt();
		
		if(a%2==0)
		{
			System.out.println("Number is even");
		}
		else
		{
			System.out.println("Number is odd");
		}
		
		
		System.out.println("Enter two numbers: ");
		int c=sc.nextInt();
		int d=sc.nextInt();
		
		if(c < d)
		{
			System.out.println(d+ "is grater than" +c);
		}
		else if(c > d)
		{
			System.out.println(c+ " is grater than" +d);
		}
		else if(c==d)
		{
			System.out.println("Both are valid");
		}

	}

}
