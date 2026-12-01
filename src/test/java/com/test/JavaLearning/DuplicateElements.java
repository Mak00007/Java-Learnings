package com.test.JavaLearning;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map.Entry;
import java.util.Set;

public class DuplicateElements {

	public static void main(String[] args)
	{
		int [] arr = {5,6,3,5,5,6,4};
	/*	HashSet<Integer> hs = new HashSet<>();
		System.out.println("Duplicate elements are :");
		for(int n : arr)
		{
			if(hs.add(n)==false)
			{
				System.out.print(n+",");
			}
		}
		*/
		
		HashMap<Integer,Integer> hm = new HashMap<> ();
		
		for(int m : arr)
		{
			Integer count = hm.get(m);
			if(count==null)
			{
				hm.put(m, 1);
			}
			else
			{
				hm.put(m, ++count);
			}
		}
		System.out.println(hm);
		
		Set<Entry<Integer,Integer>> entrySet = hm.entrySet();
		for(Entry<Integer,Integer> entry : entrySet)
		{
			if(entry.getValue()>1)
			{
				System.out.println("Duplicate elements are :"+ entry.getKey());
			}
		}
		
	
	}

}
