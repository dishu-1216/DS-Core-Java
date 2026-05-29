package second;

import java.util.Scanner;

public class Userinput {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		
		Scanner sc=new Scanner(System.in);
		//call      execute
		// sacnner is predefine class from java.util package 
		//JRE System then go to java.base then go to the java.util than we see the Scanner.class
		
		System.out.println("Enter the two number:");
		int a=sc.nextInt();
		int b=sc.nextInt();
		// nextInt() is predefine function of scanner class
		// it will allow only integer value to store inside the variable 
		
		System.out.println("Addition is "+(a+b));
		
		
		System.out.println("Enter the two decimal number: ");
		double c=sc.nextDouble();
		double d=sc.nextDouble();
		System.out.println("Subtarction is "+(c-d));
		//double is the datatype that store yhe decimal number 
		// 12.3333333333333335
		
		
		System.out.println("Enter the two float number:");
		float e=sc.nextFloat();
		float f=sc.nextFloat();
		System.out.println("Multipalcation is "+(e*f));
		
		//float is the datatype that store the decimal number 
		// 12.335
		

	}

}
