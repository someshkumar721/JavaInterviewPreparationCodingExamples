package GussTheOutPut;

public class TestCases {
	
public static void main1(String[] args) {
		
		String str = "Hello,somesh";
		if(str.contains("somesh")) {
			
			System.out.println("A");
			
		}else if(str.indexOf("o")==8){
			
			System.out.println("B");
		}
		else {
			System.out.println("Nothing");
		}
	}
public static void main2(String[] args) {
	
	int x =5;
	int y =10;
	int z = (x<y)?x+y:x-y;
	if(z>0) {
		System.out.println("Positive");
	}else if(z<0) {
		System.out.println("nagitive");
	}
	else {
		System.out.println("Zero");
	}
	
}
public static void main3(String[] args) {
	
	String str = "hello";
	String str1 = "hai";
	String str2 = str+str1;
	System.out.println(str2=="hellohai");
}
public static void main(String[] args) {
	int num = 0;
	for(int i=0; i<10; i++) {
		
		if(i%2==0) {
			num +=i;
		}else {
			num -=i;
			
		}
		System.out.println(num);
	}
	
}
}
