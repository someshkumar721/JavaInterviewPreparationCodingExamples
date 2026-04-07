package Thread.com;



public class ThreadImpl implements Runnable {

	@Override
	public void run() {
		
		System.out.println("Thread is Running");
		
	}

	public static void main(String[] args) {
		
		ThreadImpl t = new ThreadImpl();
		Thread t1 = new Thread (t);
		t1.start();
		
	}

}
