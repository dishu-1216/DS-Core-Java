package second;

import java.util.Arrays;
import java.util.Scanner;

public class Array {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Scanner sc=new Scanner(System.in);
		
		int a[] = {12,32,65,45,98,78};
		
		//                 is use to meauser the length
		System.out.println(a.length);
		 
		
		//            0<16
		for (int i=0; i<a.length; i++)
		{
			             //     position   1   value  a[0]
			System.out.println("Position "+i+ "Value"+a[i]);
		}
		
		//with user input 
		int b[]=new int[4];
		
		System.out.println("Enter any 4 number:-");
		b[0]=sc.nextInt();
		b[1]=sc.nextInt();
		b[2]=sc.nextInt();
		b[3]=sc.nextInt();
		
		System.out.println(Arrays.toString(b));
		//toString is the predefined class from java.util package
		//toString is predefined method of arrays
        //toString is used to print all values together
		//toString is  also used to prevent garbage values 
		
		
		int d[]= {10,20,30,40,50};
		
		int n[]=Arrays.copyOf(b, 8);
		
		System.out.println("Array data of b varible:"+Arrays.toString(d));
		
		System.out.println("Array data of n variable:"+Arrays.toString(n));
		
		
	}

}
