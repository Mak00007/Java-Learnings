package com.test.JavaLearning;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map.Entry;
import java.util.Set;
import java.util.SortedSet;
import java.util.TreeSet;

public class DuplicateWords {

	public static void main(String[] args) 
	{
		String str = "APPLE ORANGE MANGO BANANA ORANGE APPLE";
		String str1 = "my my name name is mak mak";
		String [] arr = str1.split(" ");
		
		/*HashMap<String, Integer> hm = new HashMap<> ();
		
		for(String s : arr)
		{
			if(hm.containsKey(s))
			{
				hm.put(s, hm.get(s)+1);
			}
			else
			{
				hm.put(s, 1);
			}
		}
		System.out.println(hm);
		
		Set<Entry<String, Integer>> entrySet = hm.entrySet();
		System.out.println(entrySet);
		
		for(Entry<String,Integer> e : entrySet)
		{
			if(e.getValue()>1)
			{
				System.out.println("Duplicate String is :"+ e.getKey());
			}
			
		}
		*/
		
		SortedSet<String> ss = new TreeSet<String> ();
		for(String s : arr)
		{
			ss.add(s);
		}
	//	System.out.println(ss);
		System.out.println(ss.reversed());
		
		
		
	}

}
