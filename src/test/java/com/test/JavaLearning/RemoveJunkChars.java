package com.test.JavaLearning;

public class RemoveJunkChars {

	public static void main(String[] args) 
	{
		String str = "%^0543&*(It^&*was)(*&from^&*(Infite";
		str = str.replaceAll("[^a-zA-Z0-9]", " ");
		System.out.println(str);
	}

}
