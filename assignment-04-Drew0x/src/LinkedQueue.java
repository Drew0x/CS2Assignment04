public class LinkedQueue<T> {
   
	private Node firstNode = null;
	private Node lastNode = null;
	
    public void enqueue(T item) {
    	Node newNode = new Node(item, null);
    	if (isEmpty()) {
    	firstNode = newNode;
    	}
    	else {
    	lastNode.setNextNode(newNode);
    	}
    	lastNode = newNode;
    }
  
    public T dequeue() {
    	T front = peek();
    	firstNode.setData(null);
    	firstNode = firstNode.getNextNode();
    	if (firstNode == null) {
    	lastNode = null;
    }
    	return front;
    }

    public T peek() {	
    	return (T) firstNode.getData();
    }

    public boolean isEmpty() {
    	return (firstNode == null) && (lastNode == null);
    }
  

    public void printQueue() {
    	Node current = firstNode;
    	while (current != null) {
    	System.out.println(current.getData());     
    	current = current.getNextNode();
    }
    
    }
    
    private class Node <T>
    {
       private T data; // Entry in queue
       private Node next; // Link to next node
       
       private Node(T dataPortion)
       {
          data = dataPortion;
          next = null;
       } // end constructor
       
       private Node(T dataPortion, Node linkPortion)
       {
          data = dataPortion;
          next = linkPortion;
       } // end constructor
       
       private T getData()
       {
          return data;
       } // end getData
       
       private void setData(T newData)
       {
          data = newData;
       } // end setData
       
       private Node getNextNode()
       {
          return next;
       } // end getNextNode
       
       private void setNextNode(Node nextNode)
       {
          next = nextNode;
       } // end setNextNode
    } // end Node
}
