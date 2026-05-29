package second;

import java.util.Scanner;

public class staticdemo {
	
	
	static Scanner sc= new Scanner(System.in);
	
	public static void add()
	{
		int a=12,b=23;
		System.out.println("Addition :"+(a+b));
	}
	
	public static void PinLogin()
	{
		System.out.println("Enter the pin number:");
		String c=sc.next();
		
		if(c.equals("123456"))
		{
			System.out.println("Pin is valid");
		}
		else
		{
			System.out.println("Pin is invalid");
			PinLogin();
		}
		
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		
		add();
		staticdemo.add();
	// CLASSNAME.static_method_name();	
		
		PinLogin();
		
	}

}
