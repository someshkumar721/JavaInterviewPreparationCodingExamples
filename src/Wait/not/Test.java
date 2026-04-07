package Wait.not;

public class Test {

	public static void main(String[] args) {
		
		WaitNotifi a = new WaitNotifi();
		Thread t = new Thread() {
			
			public void run()
			{
				a.Withdraw(10000);
			}
		};
		
        Thread t1 = new Thread() {
			
			public void run()
			{
				a.Withdraw(15000);
			}
		};
        Thread t2 = new Thread() {
			
			public void run()
			{
				a.Diposit(50000);
			}
		};
		t.start();
		t1.start();
		try {
			Thread.sleep(1000);
			t2.start();
		} catch (InterruptedException e) {
			
			e.printStackTrace();
		}
		
		
	}
	}

