package entityTree;

import java.util.Scanner;

public class Main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		genTree<String> NewTree = new genTree<String>();
		file File = new file();
		
		String path="C:\\Users\\user\\Desktop\\entities_hierarchy.txt";
//		String pathOut="C:\\Users\\user\\Desktop\\toto.txt";
		
		file.readFile(path, NewTree);
		//writeFile(pathOut);
		NewTree.preOrderTrPrint(NewTree.getRoot(), "-");
		
		NewTree.printChildrensList("car");
		NewTree.mostDiverseSubSpecie("car");
		System.out.println(NewTree.lowestCommonAncestor("felidae", "canidae"));
		
		//Game part
		GuessGame game = new GuessGame(NewTree);
		Scanner scanner = new Scanner(System.in);
		String mode = scanner.nextLine().toLowerCase();
		boolean advancedMode = !mode.equals("yes");
		
		game.play(advancedMode);
		
		scanner.close();
		
	}
}
