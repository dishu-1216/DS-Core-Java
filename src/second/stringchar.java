package second;

import java.util.Arrays;
import java.util.Scanner;

public class stringchar {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
				Scanner sc=new Scanner(System.in);
				
				
				
				System.out.println("Enter any length you want:");
				int k=sc.nextInt();
				
				
				
				int l[]=new int[k];
				
				System.out.println("Enter any " +l.length+ "number");
				
					for(int i=0; i<l.length;i++)
						
					{
						l[i]=sc.nextInt();
					}
					System.out.println(Arrays.toString(l));
				
					
				
			
				String a="Hii Disha Palkar";
				String b="Hii disha PALKAR";
				
				//charAt funcation:
				
				for(int i=0;i<a.length();i++)
				{
					System.out.println("Position is " +i+ " Value " + a.charAt(i));
				}
				
				//trim and replace function
				System.out.println(a.trim());
				System.out.println(a.replace("Disha", "reshma"));
				
				//upper and lower case function
				System.out.println("UPPER CASE DATA:- " +a.toUpperCase());
				
				System.out.println("LOWER CASE DATA:-"+b.toLowerCase());
				
				
				//substring
				System.out.println(a.substring(3,10));
				
				//contains
				if(a.contains("disha"))
				{
					System.out.println("Match found");
				}
				else
				{
					System.out.println("Match is not found");
				}
				
				//startswith   used for serch 
				if(a.startsWith("disha"))
				{
					System.out.println("Data had disha word");
				}
				else 
				{
					System.out.println("Data does not disha word");
				}
				
				//ends with
				if(a.endsWith("palkar"))
				{
					System.out.println("Match successfully");
					
				}
				else
				{
					System.out.println("Match unsuccessfully");
				}
				
				
				
				
				
				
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
			/// nextLine is predefined method of scanner class	
			/// it is used to store all charaters give by the user in variable
				
				System.out.println("Hiiiii "+m);
				
				
				

			}

		


	}


