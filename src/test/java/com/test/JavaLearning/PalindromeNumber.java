package com.test.JavaLearning;

//import java.util.Scanner;

public class PalindromeNumber {

	public static void main(String[] args) 
	{
		
			int onum = 123454321;
			int num = onum;
			int rev = 0;
			while(num!=0)
			{
				rev = rev*10+num%10;
				num= num/10;
			}
			if(onum==rev) 
			{
				System.out.println("Number is palindrome");
				
			}
			else
			{
				System.out.println("not palindrome");
			}
		}
		
	}


