
package second;

import java.util.Scanner;

public class Graternumberfind {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Scanner sc=new Scanner(System.in);

		
		
		System.out.println("Enter the number:");
		int a=sc.nextInt();
		int b=sc.nextInt();
		
		if(a<b)
		{
			System.out.println(b+"Number is grater than"+a);
			
		}
		else if (a>b)
		{
			System.out.println(a+"Number is smaller than"+b);
		}
		else if(a==b)
		{
			System.out.println("Both number are same.");
		}
	}


}
