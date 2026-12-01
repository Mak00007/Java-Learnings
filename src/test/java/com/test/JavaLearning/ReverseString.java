package com.test.JavaLearning;

public class ReverseString {

	public static void main(String[] args)
	{
		String str = "I am coming from Pune";
		String[] sArr = str.split(" ");
		for(int i=sArr.length-1;i>=0;i--)
		{
			System.out.print(sArr[i]+" ");
		}
	}

}
