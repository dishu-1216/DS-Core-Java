package second;

import java.util.Scanner;

public class String1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		
		
		
		String a="Hii Disha Palkar";
		String b="Hii disha PALKAR";
		
		if(a.equals(b))
		{
			System.out.println("Match found");
		}
		else
		{
			System.out.println("Match not found");
		}
		if(a.equalsIgnoreCase(b))
		{
			System.out.println("Match found");
		}
		else
		{
			System.out.println("Match not found");
		}
		
		System.out.println("Enter your name:");
		String n=sc.next();
	//  next() is predefined method of scanner class
	//  it is used to store only first single word in variable
		
		System.out.println("Welcome "+n);
		
		System.out.println("Enter your name:");
		String m=sc.nextLine();
	/// nextLine is predefined method od scanner class	
	/// it is used to store all charaters give by the user in variable
		
		System.out.println("Hiiiii "+m);
		
		
		

	}

}
