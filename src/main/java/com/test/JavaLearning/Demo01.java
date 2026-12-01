package com.test.JavaLearning;
import java.util.*;
import java.util.Map.Entry;

public class Demo01 
{
	//print the last occurrence of a repeated char in a string
	public static void main(String[] args)
	{
		String str = "hellothere";
		char[] ch = str.toCharArray();
		Map<Character,Integer> lm = new LinkedHashMap<> ();
		for(char c : ch)
		{
			Integer count = lm.get(c);
					if(count!=null)
					{
						lm.put(c, ++count);
					}
					else
						lm.put(c, 1);
		}
	//	System.out.println(lm);
		
		Set<Entry<Character,Integer>> entries = lm.entrySet();
	//	System.out.println(entries);
		
		for(Entry<Character,Integer> entry: entries)
		{
			if(entry.getValue()==1)
			{
				System.out.println(entry.getKey());
				break;
			}
		}
	}
	
	

}
