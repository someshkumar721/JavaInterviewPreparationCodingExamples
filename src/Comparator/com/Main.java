package Comparator.com;

import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.TreeSet;

public class Main {

	public static void main(String[] args) {
		
		TreeMap<Student, Subject> t = new TreeMap((new BasedOnName()));
		t.put(new Student(1,"Somesh",24,"Mba"), new Subject(1,"Economic",25000));
		t.put(new Student(1,"Ahudha",22,"Btech"), new Subject(1,"EEE",35000));
		t.put(new Student(1,"Sadvi",25,"Mca"), new Subject(1,"Com",25412));
		t.put(new Student(1,"Asrah",24,"Msc"), new Subject(1,"Science",31520));
		
		Set<Map.Entry<Student, Subject>> s =t.entrySet();
		 
		 for(Map.Entry<Student, Subject> x:s)
		 {
			 System.out.println(x);
		 }
	
	}
}
