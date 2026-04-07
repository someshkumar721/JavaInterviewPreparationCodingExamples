package Hashing.com;

import java.util.Iterator;
import java.util.TreeSet;

public class Treesets {

	public static void main(String[] args) {
		
		TreeSet<Integer> t = new TreeSet<Integer>();
		t.add(12);
		t.add(14);
		t.add(54);
		t.add(2);
		
		 Iterator<Integer> i =t.iterator();
		 
		 while(i.hasNext())
		 {
			 Integer x = i.next();
			 System.out.println(x);
		 }

	}

}
