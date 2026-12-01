package com.test.JavaLearning;

import java.util.*;

public class DiffMapSet {

	public static void main(String[] args) 
	{
		TreeSet<String> hs = new TreeSet<> ();
		hs.add("Nami");
		hs.add("Nora");
		hs.add("Nora");
		hs.add("Nora");
		hs.add("Manu");
		System.out.println("Descending Order - "+hs.descendingSet());
		String[] arr = hs.toArray(new String[0]);
		
		for(int i=arr.length-1;i>=0;i--)
		{
			System.out.print(arr[i]+" ");
		}
		
	
		HashMap<String,Integer> hm = new HashMap<> ();
		hm.put("Namita", 5);
		hm.put("Nora", 7);
		hm.put("Mak", 4);
		hm.put("Nora", 8);
		hm.put("Mak", 2);
		
	//	System.out.println(hm);
		
	}

}
