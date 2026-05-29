package second;



public class Arrayassig {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		
		int a[]= {12,13,78,89,34,23};
		
		
		System.out.println(a.length);
		          //  0<6
		for (int i=0; i<a.length; i++)
		{
		
		//(a[0]%2==0)
		//(12%2==0)	
		if(a[i]%2==0)
		{
			System.out.println(+a[i] +" is even number.");
		}
		else
		{
			System.out.println(+a[i]+ " is odd number.");
		}
		

	}
}

}
