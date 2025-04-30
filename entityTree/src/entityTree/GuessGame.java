package entityTree;

import java.util.LinkedList;
import java.util.Random;
import java.util.List;
import java.util.Scanner;

public class GuessGame {
	private genTree<String> tree_;
	private Scanner scanner_ =  new Scanner(System.in);
	private int maxQuestions_ = 7;
	private Random random = new Random();

	
	public GuessGame(genTree<String> tree)
	{
		this.tree_ = tree;
	}
	
	public void play() // easy game first Scenario
	{
		 Node<String> current = tree_.getRoot(); // starts at the top
	     System.out.println("Think of an entity: ");
	     int index = 0;
	     
	     while (maxQuestions_ > 0)
	     {
	    	 LinkedList<Node<String>> currentChildren = current.getChildren();
	    	 System.out.println("Is your entity a "+currentChildren.get(index).getData() );
	    	 int answer = scanner_.nextInt();
	    	 
	    	 if (answer == 1)// if yes
	    	 {	
	    		 if (currentChildren.get(index).isExternal())// if its a leaf its the right entity
	    		 {
	    			 System.out.println("Your entity is " +currentChildren.get(index).getData());
	    			 maxQuestions_= -1;
	    		 }
	    		 else // else is goes to the children of the node
	    		 {
	    			 current = currentChildren.get(index);
	    		 }
	    		 index = 0;
	    	 }
	    	 else // if no
	    	 {
	    		 if (currentChildren.size() == index + 2)  // if node only has one sibling left
	    		 {
	    			 current = currentChildren.get(index + 1); // automatically goes to that node
	    			 index = 0;
	    		 }
	    		 else // goes to the next sibling
	    		 {
	    			 index++;
	    		 }
	    	 }
	    	 maxQuestions_--;
	     }
	     if (maxQuestions_==0) // if runs out of questions
	     {
	    	 System.out.println("coulnd't guess");
	     }
	}
	
	public void PlayAdvanced()
	{
		Node<String> current = tree_.search(tree_.getRoot(), "mammal"); // starts halfWay
		System.out.println("Think of an entity: ");
		int index = 0;
		Boolean parentChecked = false;
		maxQuestions_ = 7;
		while (maxQuestions_ > 0)
		{
	    	 LinkedList<Node<String>> currentChildren = current.getChildren();
	    	 System.out.println("Is your entity a "+currentChildren.get(index).getData() );
	    	 int answer = scanner_.nextInt();
	    	 
	    	 if (answer == 1) // if yes
	    	 {	
	    		 if (currentChildren.get(index).isExternal()) // if leaf = correct guess
	    		 {
	    			 System.out.println("Your entity is " +currentChildren.get(index).getData());
	    			 maxQuestions_= -1;
	    		 }
	    		 else // goes to the first children of node
	    		 {
	    			 current = currentChildren.get(index);
	    		 }
	    		 index = 0;
	    		 parentChecked = true;
	    	 }
	    	 else // if no
	    	 {
	    		 if (parentChecked) // if nodes parent was already checked current becomes the next sibling
	    		 {
		    		 if (currentChildren.size() == index + 2) // if it only has one sibling left
		    		 {
		    			 current = currentChildren.get(index + 1); // current becomes the last sibling
		    			 index = 0;
		    		 }
		    		 else // goes to the next sibling
		    		 {
		    			 index++;
		    		 }
	    		 }
	    		 else // goes to the parent node
	    		 {
		    		 current = current.getParent();
	    		 }
	    	 }
	    	 maxQuestions_--;
	     }
	     if (maxQuestions_==0) // if runs out of questions
	     {
	    	 System.out.println("coulnd't guess");
	     }
	}
	
	public void PlaySecondScenario()
	{
		int nbQuestions = 5;
		int correctAnswer = 0;
		String result = " you lost!";
		// list of leaf nodes
		List<Node<String>> lstLeafs = tree_.getExternalNodes(); // gets list of leafs
		// list of parent nodes
		List<Node<String>> lstParents = tree_.getInternalNodes(); // gets list of parents
		
		System.out.println("Second Scenario: Answer questions correctly");
		
		for (int i = 0; nbQuestions > 0; i++)
		{
			Node<String> randomLeaf = lstLeafs.get(random.nextInt(lstLeafs.size())); // picks random leaf
			Node<String> randomParent = lstParents.get(random.nextInt(lstParents.size())); // picks random parent
			
			System.out.println("is "+randomLeaf.getData()+" a subtype of "+randomParent.getData());
			List<Node<String>> lstChildren= randomParent.getChildren(); // gets the list of child of parent
			int answer = scanner_.nextInt();
			// checks if parent contains leaf
			if (lstChildren.contains(randomLeaf) && answer==1 || !lstChildren.contains(randomLeaf) && answer!=1) // if correct
			{
				correctAnswer++;
			}
			nbQuestions--;
		}
		if(correctAnswer==5) {result = " you won!";}
		
		System.out.println("you got "+correctAnswer+"/5 correct, "+result);
	}
	
	
}
