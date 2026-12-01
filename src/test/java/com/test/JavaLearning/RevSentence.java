package com.test.JavaLearning;

public class RevSentence {

	public static void main(String[] args) 
	{
		
		String str = "Mak is my name around college buddies";
		System.out.println("Original Sentence is: "+str);
		String[] arr = str.split(" ");
		System.out.print("Reverse Sentence is: ");
		for(int i=arr.length-1;i>=0;i--)
		{
			System.out.print(arr[i]+" ");
		}
	}

}
