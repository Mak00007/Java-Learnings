package com.test.JavaLearning;

//prime no.s between 50 to 100
public class PrimeCheck 
{
	
	public static void main(String[] args) 
	{
		
		
		for(int num=50; num<=100; num++)
		{
			boolean isPrime=true;
			
			for(int i=2;i<num/2;i++)
			{
				if(num%i==0)
				{
					isPrime=false;
				}
			}
			
			if(isPrime)
			{
				System.out.print(num+" - ");
			}
			
		
		}

	}
}
