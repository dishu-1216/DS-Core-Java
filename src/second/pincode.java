package second;

import java.util.Scanner;

public class pincode {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
	
		Scanner sc=new Scanner(System.in);
		String a="1234";
		
		
		System.out.println("Enter your pin code:");
		String b=sc.next();
		
		if(a.equals(b))
		{
			System.out.println("Number is valid.");
		}
		else
		{
			System.out.println("Number is invaild.");
			System.out.println("Please enter vaild pin code");
		}
		
		
		
		
	
		System.out.println("Enter your pin code:");
		String d=sc.next();
		
		if(a.equals(d))
		{
			System.out.println("Number is valid.");
		}
		else
		{
			System.out.println("Number is invaild.");
			System.out.println("Please enter vaild pin code");
		}
		
		
		
		
		System.out.println("Enter your pin code:");
		String c=sc.next();
		
		if(a.equals(c))
		{
			System.out.println("Number is valid.");
		}
		else
		{
			System.out.println("Number is invaild.");

			System.out.println("Your accounct is block");
		}
		
		

	}

}
