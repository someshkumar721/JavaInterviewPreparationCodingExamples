package Wait.not;

public class WaitNotifi {

public  static  int balance = 5000;
	
	public synchronized void Withdraw(int wamount)
	{
		System.out.println("Current balance --"+balance);
		if(wamount<=balance) {
		balance = balance-wamount;
		System.out.println("After withdraw amout"+balance);
		}
		else {
			System.out.println("insuffisent balance");
		}
		try {
			System.out.println("I need enter waiting state");
			wait();
			System.out.println("Notification redived");
			balance = balance-wamount;
			System.out.println("After withdraw amout"+balance);
			
			
		} catch (InterruptedException e) {
			
			e.printStackTrace();
		}
	
	}
	public synchronized void Diposit(int damount)
	{
		System.out.println("Diposit amount --"+damount);
		notify();
		balance = balance+damount;
		System.out.println("After dipodit amount --"+balance);
		System.out.println("I send notification");
		
	}
}
