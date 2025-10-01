package my_practise;

public class SplitString {
	public static void main(String[] args) {
//		String name  = "Nishant Ghorpade";
//		
//		StringBuilder bul = new StringBuilder(name);
//		
//		String rev = bul.reverse().toString();
//		
//		System.out.println(rev);
//		
//		System.out.println(name.substring(0, 7));
//		System.out.println(name.substring(8, 16));
//		
//		String[] parts = name.split(" ");
//		for(String i: parts) {
//			System.out.println(i);
//		}
		
//		int[] arr = {23,34,56,45};
//		
//		int max = arr[0];
//		
//		for(int i=0; i<arr.length; i++) {
//			if(max < arr[i]) {
//				max = arr[i];
//			}
//			
//		}
//		System.out.println(max);
		
		
		
		String name = "chaitanya";
		
	//	StringBuilder bul = new StringBuilder(name);
		
//		System.out.println(bul.reverse());
		
		char[] arr = name.toLowerCase().toCharArray();
		for(int i=0; i<arr.length; i++) {
			int count = 1;
			for(int j=i+1; j<arr.length; j++) {
				if(arr[i] == arr[j]) {
					count++;
				}
			}
			
			if(count > 1) {
				boolean print = false;
				for(int k=0; k<i; k++) {
					if(arr[k] == arr[i]) {
						print = true;
						break;
					}
				}
				
				
				if(!print) {
					System.out.println(arr[i]);
					System.out.println(arr[i] + ":" + count + " times");
				}
			}
		}
		
		
	}

}