package First;

import java.util.Scanner;

public class practice {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
	Scanner sc= new Scanner(System.in);
	String rev = sc.next();
	
	System.out.println("Enter any word:");
	
	for(int i=rev.length()-1;i>=0;i--)
	{
		String c=chartAt(i);
	}
		
	System.out.println(c);
		

	}

}
