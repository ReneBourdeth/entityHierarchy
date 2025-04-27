package entityTree;

import java.util.List;
import java.util.Scanner;

public class GuessGame {
	private genTree<String> tree;
	private Scanner scanner;
	private int maxQuestions = 7;
	
	public GuessGame(genTree<String> tree) {
		this.tree = tree;
		this.scanner = 	new Scanner(System.in);
	}
	
	public void play(boolean advancedMode) {
	      System.out.println("Think of an entity. I will try to guess it in " + maxQuestions + " questions!");

	        Node<String> current = tree.getRoot();
	        int questionsLeft = maxQuestions;

	        while (questionsLeft > 0) {
	            if (current.getChildren().isEmpty()) {
	                System.out.println("Is it a " + current.getData() + "? (yes/no)");
	                String answer = scanner.nextLine().toLowerCase();
	                if (answer.equals("yes")) {
	                    System.out.println("Guessed it");
	                } else {
	                    System.out.println("Couldn't guess it");
	                }
	                return;
	            }

	            Node<String> next = chooseNext(current, advancedMode);
	            System.out.println("Is it a kind of " + next.getData() + "? (yes/no)");
	            String answer = scanner.nextLine().trim().toLowerCase();

	            if (answer.equals("yes")) {
	                current = next;
	            } else {
	                current.getChildren().remove(next); // remove wrong path
	            }
	            questionsLeft--;
	        }
	        System.out.println("I couldn't guess your entity in 7 questions. You win!");
	}
	
	private Node<String> chooseNext(Node<String> current, boolean advancedMode) {
		List<Node<String>> children = current.getChildren();
		
		//Adanced mode searches for the biggest tree and analyzes all children
		if(advancedMode) {
			
			Node<String> bestChild = null;
			int maxSubtree = -1;
			for(Node<String> child: children) {
				int size = tree.subtreeSize(child);
				if(size> maxSubtree) {
					maxSubtree = size;
					bestChild = child;
				}
			}
			return bestChild;
		}
		else {
			return children.getFirst();
		}
	}
}
