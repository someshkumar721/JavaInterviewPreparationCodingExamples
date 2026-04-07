package Metaspace.com;

import javassist.CannotCompileException;
import javassist.ClassPool;

public class MetaspaceMemory {

	public static void main(String[] args) throws InterruptedException, CannotCompileException, RuntimeException {
		
		 System.out.println("Starting...");
	        ClassPool cp = ClassPool.getDefault();
	        for (int i = 0; i < 1_500_000; i++) {
	            if (i%50000 == 0) {
	                System.out.println(">> Sleeping for "+i);
	                Thread.sleep(100);
	            }
	            String className = "com.waitingforcode.metaspace.MemoryTroubler" + i;
	            cp.makeClass(className).toClass();
	        }
	}

}
