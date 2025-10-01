package ExceptionHandling;

public class ArthimeticException {
	public static void main(String[] args) {
		arthimeticExcetion(45);
	}

	
	public static void arthimeticExcetion(int age) {
		
		try {
			if( age > 18) {
				throw new Exception ("Its is an arthimetic issue");
			}
			
		} catch(Exception e) {
			System.out.println(e.getMessage());
		}
		
	}
}	
