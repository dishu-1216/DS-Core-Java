package second;
import java.util.Scanner;

public class demopin {
	

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		
		  Scanner sc=new Scanner(System.in);


	            System.out.println("Enter your pin code:");
	            String Pin = sc.next();
	            
	            for(int i=1;i<=3;i++)
	            {
	            	if(i<=2)
	            	{
	            		if(Pin.equals("12345"))
	            		{
	            			System.out.println("Pin is vaild");
	            			break;
	            		}
	            		else
	            		{
	            			System.out.println("Pin is invaild ...please try again");
	            			Pin=sc.next();
	            			
	            		}
	            	}
	            	else if(i==3)
	            	{
	            		System.out.println("Account is blocked");
	            	}
	            	

	            }
	        }

	}
	


