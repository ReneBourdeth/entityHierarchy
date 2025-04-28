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
	
	public void play() 
	{
		 Node<String> current = tree_.getRoot();
	     System.out.println("Think of an entity: ");
	     int index = 0;
	     
	     while (maxQuestions_ > 0)
	     {
	    	 LinkedList<Node<String>> currentChildren = current.getChildren();
	    	 System.out.println("Is your entity a "+currentChildren.get(index).getData() );
	    	 int answer = scanner_.nextInt();
	    	 
	    	 if (answer == 1)
	    	 {	
	    		 if (currentChildren.get(index).isExternal())
	    		 {
	    			 System.out.println("Your entity is " +currentChildren.get(index).getData());
	    			 maxQuestions_= -1;
	    		 }
	    		 else
	    		 {
	    			 current = currentChildren.get(index);
	    		 }
	    		 index = 0;
	    	 }
	    	 else
	    	 {
	    		 System.out.println(currentChildren.size());
	    		 System.out.println(index);
	    		 if (currentChildren.size() == index + 2)
	    		 {
	    			 current = currentChildren.get(index + 1);
	    			 index = 0;
	    		 }
	    		 else
	    		 {
	    			 index++;
	    		 }
	    	 }
	    	 maxQuestions_--;
	     }
	     if (maxQuestions_==0)
	     {
	    	 System.out.println("loserrr");
	     }
	}
	
	public void playAdvanced()
	{
		Node<String> current = tree_.search(tree_.getRoot(), "mammal");
		System.out.println("Think of an entity: ");
		int index = 0;
		Boolean parentChecked = false;
	     
		while (maxQuestions_ > 0)
		{
	    	 LinkedList<Node<String>> currentChildren = current.getChildren();
	    	 System.out.println("Is your entity a "+currentChildren.get(index).getData() );
	    	 int answer = scanner_.nextInt();
	    	 
	    	 if (answer == 1)
	    	 {	
	    		 if (currentChildren.get(index).isExternal())
	    		 {
	    			 System.out.println("Your entity is " +currentChildren.get(index).getData());
	    			 maxQuestions_= -1;
	    		 }
	    		 else
	    		 {
	    			 current = currentChildren.get(index);
	    		 }
	    		 index = 0;
	    		 parentChecked = true;
	    	 }
	    	 else
	    	 {
	    		 if (parentChecked)
	    		 {
	    			 System.out.println(currentChildren.size());
		    		 System.out.println(index);
		    		 if (currentChildren.size() == index + 2)
		    		 {
		    			 current = currentChildren.get(index + 1);
		    			 index = 0;
		    		 }
		    		 else
		    		 {
		    			 index++;
		    		 }
	    		 }
	    		 else
	    		 {
		    		 current = current.getParent();
	    		 }
	    	 }
	    	 maxQuestions_--;
	     }
	     if (maxQuestions_==0)
	     {
	    	 System.out.println("loserrr");
	     }
	}
	
	public void PlaySecondScenario()
	{
		Node<String> current = tree_.search(tree_.getRoot(), "vertebrates");
		 LinkedList<Node<String>> currentChildren = current.getChildren();
		 int randIndex;
		 while (current.isInternal())
		 {
			 randIndex = random.nextInt(currentChildren.size() - 0);
			 current = currentChildren.get(randIndex);
			 currentChildren = current.getChildren();
		 }
		 System.out.println(current.getData());
		
	}
	
}
