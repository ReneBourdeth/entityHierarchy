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
		int nbQuestions = 5;
		int correctAnswer = 0;
		String result = " you lost!";
		// list of leaf nodes
		List<Node<String>> lstLeafs = tree_.getExternalNodes();
		// list of parent nodes
		List<Node<String>> lstParents = tree_.getInternalNodes();
		
		for (int i = 0; nbQuestions > 0; i++)
		{
			Node<String> randomLeaf = lstLeafs.get(random.nextInt(lstLeafs.size()));
			Node<String> randomParent = lstParents.get(random.nextInt(lstParents.size()));
			
			System.out.println("is "+randomLeaf.getData()+"a subtype of "+randomParent.getData());
			List<Node<String>> lstChildren= randomParent.getChildren();
			int answer = scanner_.nextInt();
			if (lstChildren.contains(randomLeaf) && answer==1 || !lstChildren.contains(randomLeaf) && answer!=1)
			{
				correctAnswer++;
			}
			nbQuestions--;
		}
		if(correctAnswer==5) {result = " you won!";}
		
		System.out.println("you got "+correctAnswer+"/5 correct, "+result);
	}
	
	
}
