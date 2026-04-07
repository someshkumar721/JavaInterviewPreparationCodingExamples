package ObjCls.com;

public class MainCls {

	public static void main(String[] args) {
		
		ClassLavelLock g1 = new ClassLavelLock();
        Thread t1 = new Thread(g1);
        Thread t2 = new Thread(g1);
        
        ClassLavelLock g2 = new ClassLavelLock();
        Thread t3 = new Thread(g2);
        t1.setName("t1");
        t2.setName("t2");
        t3.setName("t3");
        t1.start();
        t2.start();
        t3.start();

	}

}
