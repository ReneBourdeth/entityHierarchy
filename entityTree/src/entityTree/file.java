package entityTree;
import java.io.FileWriter;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.io.File;
import java.util.Scanner;

public class file {

	public static void main(String[] args) {
		String path="C:\\Users\\user\\Desktop\\entities_hierarchy.txt";
		String pathOut="C:\\Users\\user\\Desktop\\toto.txt";
		
		readFile(path);
		//writeFile(pathOut);
	}
	
	public static void readFile(String path, genTree tree) {
		  BufferedReader reader;
		  String data;
		  String regex1 = "[:]";
		  String regex1 = "[,]";

		  try {
		   reader = new BufferedReader(new FileReader(path));
		   String line = reader.readLine();

		   while (line != null) { // we keep looping until we reach the last line
		    System.out.println(line);
		    String[] temp = line.split(regex1);
		    data = temp[0];
		    
		    List<String> list = temp[1].split(regex2).asList(strArr);
		    
	        // Create a LinkedList and
	        // pass List in LinkedList constructor
	        children = new LinkedList<String>(list);
		    
		    System.out.println("--"); // separator line
		    line = reader.readLine(); 		    // read next line
		   }

		   reader.close();
		  } catch (IOException e) {
		   e.printStackTrace();
		  }
		
	}
	
	public static void writeFile(String path) {
		System.out.println("begg of writing.");
		String inputUser;
	try {
		  FileWriter myWriter = new FileWriter(path);
		  
		  Scanner scanner = new Scanner(System.in);
		  
		  System.out.println("New line?");
			  
		  inputUser = scanner.nextLine();
		  myWriter.write(inputUser); 

		  scanner.close(); // Close the scanner when finished
		  myWriter.close();
		  System.out.println("End of writing.");
		} catch (IOException e) {
		  System.out.println("Error--------------");
		  e.printStackTrace();
		}
    }

}
