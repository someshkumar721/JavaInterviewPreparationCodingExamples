package Sys.com;

public class Main {

	public static void main(String[] args) {
	
		Table obj = new Table();//only one object    
		MyThread t1=new MyThread(obj);    
		MyThread2 t2=new MyThread2(obj);    
		t1.start();    
		t2.start(); 

	}

}
