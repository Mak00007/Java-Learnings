package com.test.JavaLearning;

import java.util.Arrays;
import java.util.Collections;

public class DescOrderArray {

	public static void main(String[] args) 
	{
		Integer[] num = {2,4,1,8,3,4,5,9};
		Arrays.sort(num,Collections.reverseOrder());
		System.out.print(Arrays.toString(num)+" ");
		
	}

}
