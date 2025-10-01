package StreamJava;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Stream;

public class StreamJava {
	public static void main(String[] args) {
		
		List <Integer> nums = Arrays.asList(5,4,3,6,7,4,2,9,1);
//		System.out.println(nums);
		
//		Stream <Integer> data2 = nums.stream();
		
		
		
		Stream<Integer> data = nums.stream();
		long count = data.count();
		System.out.println(count);
	
		
		//data.forEach(n -> System.out.print(n));

	}

}
