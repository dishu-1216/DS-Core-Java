package second;

import java.util.Arrays;

public class lagerelement {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int a[]= {1,2,3,4,5,6,77,89};
		
		System.out.println(Arrays.toString(a));
		
		System.out.println(a.length);
		
		int num=a[0];
		
		

		 for (int i = 1; i < a.length; i++) {

	            if (a[i] > num) {
	                num = a[i];
	            }
	        }

	        System.out.println("The greatest number is: " +num);
	    }
	}

