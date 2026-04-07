package ObjCls.com;



public class ObjectlavelLock implements Runnable {
	
	 public void run() { Lock(); }
	    public void Lock()
	    {
	        System.out.println(
	            Thread.currentThread().getName());
	        synchronized (this)
	        {
	            System.out.println(
	                "in block "
	                + Thread.currentThread().getName());
	            System.out.println(
	                "in block "
	                + Thread.currentThread().getName()
	                + " end");
	        }

	    }
		
}
