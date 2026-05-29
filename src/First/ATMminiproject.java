package First;

import java.util.Scanner;

public class ATMminiproject {
	
	
	
	static Scanner sc= new Scanner(System.in);
	
	static double balance = 0.0;
	
	
	
	public static void deposit()
	{
		System.out.println("Enter the amount to deposit:");
		double dep=sc.nextDouble();
		
		if(dep>=100)
		{
			balance=balance+dep;
			System.out.println(dep+"Has been deposited successfully");
			System.out.println("\n your current Balance is " +balance);
		}
		else
		{
			System.out.println("Amount is less than Rs.100 please try again...");
			deposit();
		}
	}
	public static void withdraw()
	{
		System.out.println("Enter the amount to withdraw:");
		double with=sc.nextDouble();
		
		if(with>=100)
		{
			if(balance<=with)
			{
				System.out.println("Balance is insufficent please deposit first");
				choice();
			}
			else
			{
				balance=balance-with;
				System.out.println(with+"Has been deposited successfully");
				System.out.println("\n your current Balance is " +balance);
			}
			
		}
		else
		{
			System.out.println("Amount is less than Rs.100 please try again...");
			withdraw();
		}
	}
	
	public static void choice()
	{
		System.out.println("Enter your choice \n 1.Deposit \n 2.withdraw \n 3.Check balance");
		String ch=sc.next();
		
		
		switch(ch)
		{
		case"1":
			deposit();
			break;
		case"2":
			withdraw();
			break;
		case"3":
			System.out.println("Your current balance is " +balance);
			break;
			
			
			default:
				System.out.println("Invaild choice....");
				choice();
				
		
		}
	}
	
	
	public static void transaction()
	{
		choice();
		
		System.out.println("Do you want to continue ...yes/no");
		String ip=sc.next();
		
		
		if (ip.equalsIgnoreCase("Yes"))
		{
			transaction();
			
		}
		else if(ip.equalsIgnoreCase("no"))
		{
			System.out.println("thank you for using our servoce");
		}
		else
		{
			System.out.println("You entered wrong choice...");
			transaction();
		}
		
	}
	
	
	
	
	public static void PinVerify()

	{
		System.out.println("Enter the pin code:");
		String a=sc.next();
		
		
		for (int i=1;i<=3;i++)
		{
			if(i<=2)
			{
				if(a.equals("123456"))
				{
					System.out.println("Pin is vaild.");
					transaction();
					break;
				}
				else
				{
					System.out.println("Pin is invaild.....please try again");
					a=sc.next();
				}
			}
			else if (i==3)
			{
				if(a.equals("123456"))
				{
					System.out.println("Pin is vaild.");
					transaction();
					break;
				}
				else
				{
					System.out.println("Account is blocked....please contact bank");
					
				}
		}
		}
	}
	
	

	
	

	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		PinVerify();
		//deposit();
		//withdraw();
		//choice();
		
		

	}

}
