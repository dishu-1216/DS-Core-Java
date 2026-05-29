package second;

public class methodwithparameter {
	
	
	//method with parameter 
	
	                    //parameters 
	public void add(int a,int b,int c,int d)
	{
		System.out.println("addition:-"+(a+b+c+d));
	}
    
	//method without void
	public int mul(int e,int f)
	{
		return e*f;
	}
	
	
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		methodwithparameter md=new methodwithparameter();
		md.add(12, 25, 78, 36);
		System.out.println("mul:- "  +md.mul(12,90));

	}

}
