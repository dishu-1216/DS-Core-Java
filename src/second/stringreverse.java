package second;

import java.util.Scanner;

public class stringreverse {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		
		// enter 12 number 
		
		Scanner sc= new Scanner(System.in);
		String a="Disha";
		
		System.out.println("my name is "+a);
		
	String reverse=" "; 
		
		for(int i=a.length()-1; i>=0; i--)
		{
			reverse = reverse + a.charAt(i);
			System.out.println(i);
			
		}
		
		
		
		System.out.println("Reverse name is:");
		System.out.println(reverse);
	
		
		
	

	}

}
