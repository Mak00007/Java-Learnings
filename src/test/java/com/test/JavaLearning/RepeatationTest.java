package com.test.JavaLearning;

public class RepeatationTest {

	public static void main(String[] args)
	{
		String name = "sameer";
		int count = 0;
		char[] ch = name.toCharArray();
	//	System.out.println(ch);
		
	/*	for(int i=0; i<name.length();i++)
		{
			char x = name.charAt(i);
			if(x=='e')
			{
				count++;
			}
		}
		System.out.println("No. of occurences of e is : "+count);*/
		for(char c: ch)
		{
			if(c=='e')
			{
				count++;
			}
			
		}
		System.out.println("No. of occurences of e is : "+count);
		
		for(int i=name.length()-1;i>=0;i--)
		{
			System.out.print(name.charAt(i));
		}
		
		
		
	}
	

}

