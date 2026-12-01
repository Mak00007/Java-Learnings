package com.test.JavaLearning;

import java.util.HashMap;
import java.util.Map.Entry;
import java.util.Set;


public class Duplicacy {

	public static void main(String[] args) 
	{
		String [] arr = {"js","ts","js","java","js","ts","ts"};
		
		HashMap<String,Integer> hm = new HashMap<> ();
		
		for(String s : arr)
		{
			Integer count = hm.get(s);
			if(count==null)
			{
				hm.put(s, 1);
			}
			else
			{
				hm.put(s, ++count);
			}
		}
		
		System.out.println(hm);
		System.out.print("Duplicate words are: ");
		Set<Entry<String,Integer>> entryset =hm.entrySet();
		for(Entry<String,Integer> entry : entryset)
		{
			if(entry.getValue()>1)
			{
				System.out.print(entry.getKey()+" ");
			}
		}
		
	}

}
