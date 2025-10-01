package my_practise;

public class RvrsString {
	public static void main(String[] args) {
		
		String str = "aba";
		String reversed = "";
		
		for(int i = str.length() - 1; i>=0; i--) {
			reversed += str.charAt(i);
		}
		
		if(reversed.equals(str)) {
			System.out.println(str + " is palindrome");
		} else {
			System.out.println(str + " is not palindrome");
		}
	}

}
