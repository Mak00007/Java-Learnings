package com.test.JavaLearning;

public class NumRev {

	public static void main(String[] args) 
	{
		int num = 3456789;
		int rev = 0;
		
		while(num!=0)
		{
			rev = (rev*10)+num%10;
			num=num/10;
		}
		System.out.println("Reverse of the number is : "+rev);
	
	}

}
