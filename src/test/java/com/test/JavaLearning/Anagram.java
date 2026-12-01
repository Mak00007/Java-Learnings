package com.test.JavaLearning;

import java.util.Arrays;
import java.util.Scanner;

public class Anagram
{
	public static void main(String[] args) 
	{
		String str1 = "Silent";
		String str2 = "Listen";
		
		char[] ch1 = str1.toLowerCase().toCharArray();
		char[] ch2 = str2.toLowerCase().toCharArray();
		
		Arrays.sort(ch1);
		Arrays.sort(ch2);
		
		if(Arrays.equals(ch1, ch2))
		{
			System.out.println("It's an Anagram");
		}
		else
		{
			System.out.println("not an anagram");
		}
		
	}
	

}
