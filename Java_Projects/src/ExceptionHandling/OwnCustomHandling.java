package ExceptionHandling;

public class OwnCustomHandling extends Exception {
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	public OwnCustomHandling() {
		super("You age should be more than 18");
	}
}
