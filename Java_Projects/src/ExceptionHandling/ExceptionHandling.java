package ExceptionHandling;

public class ExceptionHandling {
	public static void main(String[] args) {
		Erromsg(14);
	}
	
	static void Erromsg(int age) {
		try {
			if(age < 18) {
			throw new OwnCustomHandling();
			}
		} catch (OwnCustomHandling e) {
			System.out.println(e.getMessage());
		}
	}
}
