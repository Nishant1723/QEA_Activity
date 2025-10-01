package FileHandling;

import java.io.File;
import java.io.IOException;

public class ReadFile {
	public static void main(String[] args) {
		
		
		try {
			
			File fi = new File("File.txt");
			
			if(fi.createNewFile()) {
				System.out.println("File created " + fi.getName());
			} else {
				System.out.println("File already existed");
			}
		} catch(IOException e) {
			System.out.println(e.getMessage());
			
		}
		
		
		
	}

}
