package entityTree;
import java.io.FileWriter;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.io.File;
import java.util.Arrays;
import java.util.LinkedList;
import java.util.List;
import java.util.Scanner;

public class file {

	public static void main(String[] args) {
		genTree<String> NewTree = new genTree<String>();
		
		String path="C:\\Users\\user\\Desktop\\entities_hierarchy.txt";
//		String pathOut="C:\\Users\\user\\Desktop\\toto.txt";
		
		readFile(path, NewTree);
		//writeFile(pathOut);
		NewTree.preOrderTrPrint(NewTree.getRoot(), "-");
	}
	
	public static void readFile(String path, genTree tree) {
		  BufferedReader reader;
		  String parentData;
		  String regex1 = "[:]\s*";
		  String regex2 = "[,]\s*";

		  try {
		   reader = new BufferedReader(new FileReader(path));
		   String line = reader.readLine();

		   while (line != null) { // we keep looping until we reach the last line
//		    System.out.println(line);
		    String[] temp = line.split(regex1);
		    parentData = temp[0];
		    
		    List<String> list = Arrays.asList(temp[1].split(regex2));
		    
	        // Create a LinkedList and
	        // pass List in LinkedList constructor
		    LinkedList<String> children = new LinkedList<String>(list);
		    
		    for (String child : children) {
		    	tree.insertNode(parentData.toLowerCase(), child.toLowerCase());
		    }
		    
//		    System.out.println("--"); // separator line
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
