package com.test.JavaLearning;

import org.apache.commons.lang3.RandomStringUtils;

public class RandomData 
{
	public static String randomString()
	{
		String data=  RandomStringUtils.randomAlphanumeric(5).toLowerCase();	
		System.out.println(data);
		return data;
	}

	public static void main(String[] args) 
	{
		randomString();
	}

}
