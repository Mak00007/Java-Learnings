package com.test.JavaLearning;

import java.util.HashMap;
import java.util.Map.Entry;
import java.util.Set;

public class RepeatingStuff
{
	public static void main(String[] args) 
	{
		String str = "manuuja";
		
		char[] ch = str.toCharArray();
		
		HashMap<Character,Integer> hm = new HashMap<>();
		
		for(char c: ch)
		{
			Integer count= hm.get(c);
			if(count!=null)
			{
				hm.put(c, ++count);
			}
			else
			{
				hm.put(c, 1);
			}
		}
		
	//	System.out.println(hm);
		Set<Entry<Character,Integer>> entryset = hm.entrySet();
		for(Entry<Character,Integer> entry : entryset)
		{
			if(entry.getValue()>1)
			{
				System.out.println("Duplicate ele: "+ entry.getKey());
			}
		}
				

	}

}
