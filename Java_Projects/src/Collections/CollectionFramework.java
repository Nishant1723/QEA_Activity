package Collections;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

public class CollectionFramework {
	public static void main(String[] args) {
		List<Integer> list = new ArrayList<>();
		List<String> list1 = new LinkedList<String>();
		
		list1.add("A");
		list1.add("B");
		list1.add("C");
		list1.add("D");
		
		System.out.println(list1);
		
		list.add(1);
		list.add(2);
		list.add(3);
		list.add(4);
		
		System.out.println(list);
		
//		int primitive = 10;
//		Integer value = primitive;
		
		
	}

}
