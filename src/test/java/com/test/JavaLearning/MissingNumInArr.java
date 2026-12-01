package com.test.JavaLearning;

public class MissingNumInArr {

	public static void main(String[] args) 
	{
		int [] originalArr = {23,65,7,98,44};
		int [] arr = {23,7,98,44};
		int sum=0;
		for(int i=0;i<arr.length;i++)
		{
			sum = sum+arr[i];
		}
		
		int sum1=0;
		for(int j=0;j<originalArr.length;j++)
		{
			sum1 = sum1+originalArr[j];
		}
		
		System.out.println("Missing num is: "+ (sum1-sum));
		
		
	}

}
