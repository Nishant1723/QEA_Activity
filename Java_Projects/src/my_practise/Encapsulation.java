package my_practise;

public class Encapsulation {
	
	private int a;
	private int b;
	
	public int getA() {
		return a;
	}
	
	public void setA(int a) {
		this.a = a;
	}
	
	public int getB() {
		return a;
	}
	
	public void setB(int b) {
		this.b = b;
	}
	
	public int add () {
		return a + b;
	}
	
	public static void main(String[] args) {
		Encapsulation en = new Encapsulation();
		
		en.setA(8);
		en.setB(9);
		en.add();
		System.out.println(en.add());
	}

}
