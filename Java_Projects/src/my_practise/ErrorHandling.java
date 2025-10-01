package my_practise;

public class ErrorHandling {
	public static void main(String[] args) {
		try {
//			throwError();
			Erromsg(12);
		} catch(Exception e) {
			System.out.println(e.getMessage());
		}
		
	}
	 
	static void throwError() throws Exception {
		try {
		} catch (Exception e) {
			System.out.println(e.getMessage());
		} finally {
			System.out.println("this is executed");
		}
	} 
	
	
	
	static void Erromsg(int age) {
		try {
			if(age < 18) {
			throw new Exception("You age should be more than 18");
			}
		} catch (Exception e) {
			System.out.println(e.getMessage());
		}
		
		
	}

}
