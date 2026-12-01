package com.test.JavaLearning;

public class EraseJunkies {

	public static void main(String[] args) 
	{
		String str = "@#$23232%^&*(Hello (*%^&There";
		str = str.replaceAll("[^a-zA-Z0-9]", " ");
		System.out.println(str.trim());
	
	}

}
