package Campareble.com;



import java.util.Iterator;

import java.util.TreeSet;

public class Main {

	public static void main(String[] args) {
		
		Student s = new Student();
		s.setSid(1);
		s.setSname("Somesh");
		s.setSage(24);
		s.setSqual("Mba");
		
		Student s1 = new Student(2, "Ahudha", 22, "Btech");
		Student s2 = new Student(3, "Sadvi", 24, "Mca");
		
		TreeSet<Student> t = new TreeSet<>();
		t.add(s); 
		t.add(s1);
		t.add(s2);
		
		
		
		 Iterator<Student> i =  t.iterator();
		 while(i.hasNext())
		 {
			 Student x = i.next();
			 System.out.println(x);
		 }
		
	}

}
