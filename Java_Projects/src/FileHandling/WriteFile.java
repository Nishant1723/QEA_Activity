package FileHandling;

import java.io.FileWriter;
import java.io.IOException;

public class WriteFile {
	public static void main(String[] args) {
		
		try {
			
			FileWriter fw = new FileWriter("File.txt");
			
			fw.write("Java is good");
			fw.close();
			System.out.println("Successfully written");
		} catch(IOException e) {
			System.out.println(e.getMessage());
		}
	}

}
