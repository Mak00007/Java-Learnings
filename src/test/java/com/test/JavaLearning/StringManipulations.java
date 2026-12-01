package com.test.JavaLearning;

public class StringManipulations {

	public static void main(String[] args) 
	{
		String str = "The rain is yet to start here, so waiting";
		String str1 = "The rain is yet to Start here, so waiting";
		System.out.println(str.charAt(5));
		System.out.println(str.indexOf("s")); //10
		System.out.println(str.indexOf("s", str.indexOf('s')+1)); //started from 11th, got 19th
		System.out.println(str.indexOf("s", str.indexOf('s')+str.indexOf("s"))); //started from 20th, got 31st
		System.out.println(str.equals(str1));
		System.out.println(str.equalsIgnoreCase(str1));
		
		//spaces
		String s1 = "    hello india   ";
		String s2 = s1.trim();
		System.out.println(s2);
		System.out.println(s2.replace(" ", ""));
		
		//split
		String[] arr = str.split(" ");
		for(String s : arr)
		{
			System.out.print(s+"-");
		}
		System.out.println();
		
		//Concatenation
		System.out.println(str.concat(" here in bangalore."));
		
		String x = "hi";
		String y = "Makky";
		int a = 40;
		int b = 24;
		System.out.println(x+y+a+b);
		System.out.println(a+b+x+y);
		System.out.println(x+y+(a+b));
		
		System.out.println(str.indexOf("how"));
	}

}
