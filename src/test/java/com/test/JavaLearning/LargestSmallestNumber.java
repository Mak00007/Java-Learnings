package com.test.JavaLearning;

import java.util.Arrays;

public class LargestSmallestNumber {

	public static void main(String[] args) 
	{
		int[] numbers = {12,-33,45,3454354,-87,98};
		
		int largest = numbers[0];
		int smallest = numbers[0];
		
		for(int i=0;i<numbers.length;i++)
		{
			if(numbers[i]>largest)
			{
				largest = numbers[i];
			}
			else if(numbers[i]<smallest)
			{
				smallest = numbers[i];
			}
		}
		System.out.println("Largest no: "+largest);
		System.out.println("Smallest no: "+smallest);
		
	}

}
