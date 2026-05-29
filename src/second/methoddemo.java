package second;

import java.util.Scanner;

public class methoddemo {
	
	
	//basic method
	public void add() //declaration of  method
	{
		Scanner sc= new Scanner(System.in);
		
		System.out.println("Enter two number:");
		int a=sc.nextInt();
		int b=sc.nextInt();
		
		int c=10,d=12;
	
		System.out.println("Addition is"+(a+b));
		System.out.println("Addition is"+(c+d));
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		methoddemo m = new methoddemo();
	/// call           execute-instance od class     	
		m.add();
///    CLASSNAME objectname = new CLASSNAME
///    onjectname.METHOD_NAME();		

	}

}
