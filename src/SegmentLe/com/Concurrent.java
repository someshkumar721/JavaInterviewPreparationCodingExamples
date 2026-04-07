package SegmentLe.com;

import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class Concurrent {

	public static void main(String[] args) {
		
		Map<String, Integer> m = new ConcurrentHashMap<String, Integer>();
		//ConcurrentHashMap<String, Integer> m = new ConcurrentHashMap<String, Integer>();
		m.put("Sks", 1);
		m.put("Ash", 2);
		m.put("Mspc", 3);
		m.put("Kspc", 4);
		m.put("Srs", 5);
		
		System.out.println("map"+m);
		System.out.println(m.remove("Mspc", 3));
		     System.out.println("After removing ");
		     
		    
		 Iterator<Map.Entry<String, Integer>> i=  m.entrySet().iterator();
		 
		 while(i.hasNext())
		 {
			 Map.Entry<String, Integer> x = i.next();
			 System.out.println(x);
		 }
		
		

	}

}
