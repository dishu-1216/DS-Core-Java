package second;

public class ifelse {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int a=42;
		
		if(a%2==0)
		{
			System.out.println("Number is even");
		}
		else
		{
			System.out.println("Number is odd");
		}
		
		int c=45,d=65;
		
		if(c < d)
		{
			System.out.println(d+ "is grater than" +c);
		}
		else if(c > d)
		{
			System.out.println(c+ " is grater than" +d);
		}
		else if(c==d)
		{
			System.out.println("Both are valid");
		}

	}

}
