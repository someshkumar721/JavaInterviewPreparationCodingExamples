package OutPut;

public class Scarching {
	
	public static int Scarchint(int[]a,int kay) {
		 
		 for(int i=0; i<a.length; i++) {
			 if(a[i] == kay) {
				 return i;
			 }
		 }
		 return 2;
	 }

public static void main(String[] args) {
		
   int[] a = {20,85,99,48,26};
   int kay = 99;
   System.out.println(Scarchint(a, kay));

	}

}
