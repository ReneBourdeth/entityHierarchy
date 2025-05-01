package entityTree;

import java.util.Scanner;

public class Main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		genTree<String> NewTree = new genTree<String>();
		FileClass File = new FileClass();
		
		String path="entities_hierarchy.txt";
		
		FileClass.readFile(path, NewTree);
		//writeFile(pathOut);
		NewTree.preOrderTrPrint(NewTree.getRoot(), "-");
		
		NewTree.printChildrensList("car");
		NewTree.mostDiverseSubSpecie("car");
		System.out.println(NewTree.lowestCommonAncestor("felidae", "canidae"));
		
		//Game part
		GuessGame game = new GuessGame(NewTree);
		//game.play();
		//game.PlayAdvanced();
		game.PlaySecondScenario();
		
	}
}
