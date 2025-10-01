package my_practise;

public class Construct2 extends Construct1 {
	int c;

	public Construct2(int a, int b, int c) {
		super(a, b);
		this.c = c;
	}	
	
	int add() {
		return a + b + c;
	}
	
	public static void main(String[] args) {
		Construct2 con = new Construct2(8,9,7);
		System.out.println(con.add());
	}

}
