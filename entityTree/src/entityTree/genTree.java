package entityTree;

import java.util.LinkedList;
import java.util.Collections;
import java.util.List;

public class genTree<T> {
	private Node<T> root_;
    private int ctPositions_;

    // Constructor initializes the tree with root as null and size as zero
    public genTree() {
        this.root_ = null;
        this.ctPositions_ = 0;
    }

    // Getter for root
    public Node<T> getRoot() {
        return root_;
    }

    // Setter for root
    public void setRoot(Node<T> node) {
        this.root_ = node;
        this.ctPositions_ += 1; 
    }

    // Returns the number of nodes in the tree
    public int size() { return ctPositions_; }

    // Returns true if the tree is empty
    public boolean isEmpty() { return ctPositions_ == 0; }

    // Returns an iterable collection of all positions in the tree (pre-order traversal/)
    public Iterable<Node<T>> positions() {
        List<Node<T>> allPositions = new LinkedList<>();
        preOrderTraversalCollectPos(root_, allPositions);
        return allPositions;
    }

    // Helper method for pre-order traversal to collect all positions
    private void preOrderTraversalCollectPos(Node<T> node, List<Node<T>> allPositions) {
        if (node == null) return; // the tree is empty
        allPositions.add(node); // Add the current node: action of the visit
        for (Node<T> child : node.getChildren()) {
        	preOrderTraversalCollectPos(child, allPositions);// recursive call
        }
    }
    
    // Helper method for pre-order traversal to print all the positions
    // it takes a number of empty spaces
    public void preOrderTrPrint(Node<T> node, String emptySpaces) {
        if (node == null) return; // the tree is empty
        System.out.println(emptySpaces+node.getData());// we print the data of the node: action of the visit
        
        List<Node<T>> lstChildren=node.getChildren();// we get the list of children once
        int szList=lstChildren.size();
        
        emptySpaces+='\t';
        for(int i = 0; i < szList; i++) {
        	preOrderTrPrint(lstChildren.get(i), emptySpaces);// recursive call
        }
    }
    
    public void printChildrensList(T data)
    {
    	Node<T> node = search(root_,data);
    	if (node != null)
    	{
	       	 List<Node<T>> lstChildren= node.getChildren(); // gets list of children
	         int szList=lstChildren.size();
	         
	         System.out.println("List of Subtypes of: " +node.getData() +" NB = " +szList);
	    	for (int i = 0; i < szList; i++)
	    	{
	    		System.out.print(lstChildren.get(i).getData()+", "); // prints node
	    	}
	    	System.out.println("");
    	}
    	else 
    	{
    		System.out.println("data is not in the tree");
    	}
    
    }
    
    public void mostDiverseSubSpecie(T data) // is the longest list of children
    {
    	Node<T> node = search(root_,data);
    	if (node != null)
    	{
	       	 List<Node<T>> subTypelst = node.getChildren();
	         int szList=subTypelst.size();
	         int diversity = 0;
	         Node<T> mostDiverse = null;
	         for (int i = 0; i < szList; i++)
	         {
	        	 List<Node<T>> subTypeChildrensLst = subTypelst.get(i).getChildren();
	        	 if (diversity < subTypeChildrensLst.size()) // if children list is bigger 
	        	 {
	        		 diversity = subTypeChildrensLst.size(); // diversity becomes lists size
	        		 mostDiverse = subTypelst.get(i); // updates most diverse
	        	 }
	         }
	         System.out.println("most diverse subSpecie of " +data+": " +mostDiverse.getData());
    	}
    	else 
    	{
    		System.out.println("data is not in the tree");
    	}
    }
    
    public T lowestCommonAncestor(T data1, T data2)
    {
    	Node<T> node1 = search(root_, data1);
    	Node<T> node2 = search(root_, data2);

    	LinkedList<T> list1 = getAncestors(node1, null);
    	LinkedList<T> list2 = getAncestors(node2, null);

    	Collections.reverse(list1);
    	Collections.reverse(list2);
    	
    	int i = 0;
    	T lastCommonAncestor = this.root_.getData();
    	// loops through until parent nodes equal or checks all
    	while (i < list1.size() && i < list2.size() && list1.get(i) == list2.get(i)) 
    	{
    		lastCommonAncestor = list1.get(i);
    		i++;
    	}
    	return lastCommonAncestor;
    }
    
    public LinkedList<T> getAncestors(Node<T> node, LinkedList<T> ancestorList)
    {
    	if (ancestorList == null)
    	{
    		ancestorList = new LinkedList<T>();
    	}
    	if (node == this.root_)
    	{
    		return ancestorList;
    	}
    	ancestorList.add(node.getParent().getData());
		return getAncestors(node.getParent(), ancestorList);
    }
    
    public boolean IsDesCendantOf(Node<T> parentNode, Node<T> childNode) // check if leaf is descendant of a parent node
    {
    	LinkedList<T> list1 = getAncestors(childNode, null); // get all ancestors list
    	
    	return list1.contains(parentNode.getData()); // if parent is listed on ancestors list return true
    }
    
    // Helper method for post-order traversal to delete all the positions in the tree
    public void postOrderDelete(Node<T> node) {
        if (node == null) return; // the tree is empty
        
        List<Node<T>> lstChildren=node.getChildren();// we get the list of children once
        int szList=lstChildren.size();
        
        for(int i = 0; i < szList; i++) {
        	postOrderDelete(lstChildren.get(i));// recursive call
        }
        System.out.println("Deleting the node"+node.getData());
        node=null;
        ctPositions_--;
    }
    
    // Deletes the node with the given nodeData and attaches its children to its parent
    public boolean deleteNode(T nodeData) {
        Node<T> nodeToDelete = search(root_, nodeData);
        if (nodeToDelete == null) {
            return false; // node not found
        }

        Node<T> parentNode = nodeToDelete.getParent();
        if (parentNode == null) { // The node to delete is the root
            if (nodeToDelete.getChildren().isEmpty()) {
                root_ = null; // No other nodes, tree is empty
            } else {
                Node<T> newRoot = nodeToDelete.getChildren().get(0); // Left-most child
                root_ = newRoot; // The left-most child becomes the new root
                // Attach all other children of the old root to the new root
                for (int i = 1; i < nodeToDelete.getChildren().size(); i++) {
                    newRoot.addChild(nodeToDelete.getChildren().get(i));
                }
            }
        } else {
            // Attach all children of the deleted node to its parent
            for (Node<T> child : nodeToDelete.getChildren()) {
                parentNode.addChild(child);
            }
            // Remove the deleted node from its parent's children
            parentNode.removeChild(nodeToDelete);
        }

        ctPositions_--;
        return true;
    }

    // Searches for a node containing the given data, returns the node or null
    public Node<T> search(Node<T> node, T data) {
    	//empty tree
        if (node == null) {
            return null;
        }
        // we found the node
        if (node.getData().equals(data)) {
            return node;
        }
        // recursive call on all the children of the current node
        for (Node<T> child : node.getChildren()) {
        	Node<T> result = search(child, data);
            if (result != null) {
                return result;
            }
        }
        return null;
    }
       
    public boolean insertNode(T parentData, T newData) {
    	
    	if (this.root_ == null)
    	{
    		Node<T> root = new Node<T>(parentData, null);
    		this.setRoot(root);
    	}
        // Ensure newData is not already in the tree
    	// we start with the root of the whole tree
        if (search(root_, newData) != null) {
            return false; // newData already exists in the tree
        }

        // Search for the parent node
        Node<T> parentNode = search(root_, parentData);
        if (parentNode == null) {
        	System.out.println("parent null" + parentData);
            return false; // parentData doesn't exist
        }

        // Create the new node and add it to the parent's children
        Node<T> newNode = new Node<>(newData, parentNode);
        parentNode.addChild(newNode);
        ctPositions_++;
        return true;
    }
    
    public int subtreeSize(Node<T> node) 
    {
        if (node == null) return 0;

        int size = 1; // Count the current node itself
        for (Node<T> child : node.getChildren()) 
        {
            size += subtreeSize(child);
        }
        return size;
    }
    
    // returns list of external nodes
    public List<Node<T>> getExternalNodes() 
    {
        List<Node<T>> externalNodes = new LinkedList<>();
        collectExternalNodes(root_, externalNodes); // collects nodes
        return externalNodes;
    }
    
    private void collectExternalNodes(Node<T> node, List<Node<T>> externalNodes) // collects all external nodes recursively
    {
        if (node == null) return;
        
        if (node.isExternal()) 
        {
            externalNodes.add(node);
        }
        
        for (Node<T> child : node.getChildren()) 
        {
            collectExternalNodes(child, externalNodes);
        }
    }
    
 // returns list of internal nodes
    public List<Node<T>> getInternalNodes() 
    {
        List<Node<T>> InternalNodes = new LinkedList<>();
        collectInternalNodes(root_, InternalNodes); 
        return InternalNodes;
    }
    
    // collects internal nodes recursively
    private void collectInternalNodes(Node<T> node, List<Node<T>> InternalNodes) 
    {
        if (node == null) return;
        
        if (node.isInternal()) 
        {
            InternalNodes.add(node);
        }
        
        for (Node<T> child : node.getChildren()) 
        {
            collectInternalNodes(child, InternalNodes);
        }
    }
    
}
