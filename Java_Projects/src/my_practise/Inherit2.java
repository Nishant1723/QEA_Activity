package my_practise;

public class Inherit2 extends InheritanceJava{
	int a;
	int b;


	public void setB(int b) {
		this.b = b;
	}

	public void sub() {
		System.out.println("this is sub");
	}
	
	@Override
	public void add() {
		super.add();
		System.out.println("this is add child");
	}
	
	public static void main(String[] args) {
		Inherit2 in = new Inherit2();
		
		in.sub();
//		in.add();
		
		in.add();
	}

}
