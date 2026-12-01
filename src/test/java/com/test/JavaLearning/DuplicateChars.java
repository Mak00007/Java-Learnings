package com.test.JavaLearning;

import java.util.*;
import java.util.Map.Entry;

public class DuplicateChars {

	public static void main(String[] args) 
	{
		String str = "anuja";
		char[] ch = str.toCharArray();
	/*	HashSet<Character> hs = new HashSet<> ();
		System.out.print("Duplicate characters are: ");
		for(char c : ch)
		{
			if(hs.add(c)==false)
			{
				System.out.print(c);
			}
		}
	*/
		Map<Character,Integer> hm = new HashMap<> ();
		for(char c : ch)
		{
			Integer count = hm.get(c);
			if(count==null)
			{
				hm.put(c,1);
			}
			else
			{
				hm.put(c,++count);
			}
		}
	//	System.out.println(hm);
		
		Set<Entry<Character,Integer>> entry = hm.entrySet();
		for(Entry<Character,Integer> e : entry)
		{
			if(e.getValue()>1)
			{
				System.out.println("Duplicate elements are :-> "+e.getKey() + ": "+e.getValue());
			}
		}
		
	}

}
