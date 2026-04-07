package Com.exception;

public class UserDefinedException extends Exception {

	
	 public UserDefinedException(String s)
	    {
	        
	        super(s);
	    }
	
	    public static void main(String args[])
	    {
	    	//System.out.println(10/0);
	        try {
	           
	            throw new UserDefinedException("Hello");
	        }
	        catch (Exception ex) {
	            ex.printStackTrace();
	            System.out.println(ex.getMessage());
	        }
	    }
	}
