package ObjCls.com;

public class MainObj {

public static void main(String[] args) {
	
	ObjectlavelLock o = new ObjectlavelLock();
    Thread t1 = new Thread(o);
   
    Thread t2 = new Thread(o);
    ObjectlavelLock g1 = new ObjectlavelLock();
    Thread t3 = new Thread(g1);
    t1.setName("t1");
    t2.setName("t2");
    t3.setName("t3");
    t1.start();
    t2.start();
    t3.start();
}
}
