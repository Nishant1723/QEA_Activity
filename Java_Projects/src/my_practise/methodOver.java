package my_practise;

public class methodOver {
	public static void main(String[] args) {
		add();
		add(12);
		add("Nishant");
	}
	
	static public void add() {
		System.out.println("1");
	}
	
	static public void add(int a) {
		System.out.println("2");
	}
	
	static public void add(String name) {
		System.out.println("3");
	}

}
