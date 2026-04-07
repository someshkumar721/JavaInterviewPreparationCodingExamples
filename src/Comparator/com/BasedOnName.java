package Comparator.com;

import java.util.Comparator;

public class BasedOnName implements Comparator<Student> {

	@Override
	public int compare(Student a, Student b) {
		
		return a.getSname().compareTo(b.getSname());
	}

}
