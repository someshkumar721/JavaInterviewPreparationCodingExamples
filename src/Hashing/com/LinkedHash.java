package Hashing.com;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

public class LinkedHash {

	public static void main(String[] args) {
		
		LinkedHashMap<Integer, String> m = new LinkedHashMap<Integer, String>(); 
		
		 m.put(1, "Somesh");
		 m.put(12, "Sree");
		 m.put(33, "loki");
		 m.put(22, "Reddy");
		 m.put(145, "Lahari");
		 m.put(1, "Somesh");
		 m.put(null, null);
		
		 
	    // System.out.println(m);
		 System.out.println(m.size());
		Set<Map.Entry<Integer, String>> s= m.entrySet();
		
		for(Map.Entry<Integer, String> h:s)
		{
			System.out.println(h.getKey()+"--"+h.getValue());
		}

	}

}
