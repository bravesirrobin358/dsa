/** 
 * Builds a singly linked list of size 5 and prints it to the console.
 * 
 * @author Jochen Lang
 */

class LinkList {
    DNode llist;

    LinkList( int sz ) {
	if ( sz <= 0 ) {
	    llist = null;
	}
	else {
	    // start with list of size 1
	    llist = new DNode( "0", null,null); 
	    DNode current = llist; // temp DNode for loop
	    // add further DNodes
	    for ( int i=1; i<sz; ++i ) {
		// create DNode and attach it to the list
		DNode DNode2Add = new DNode( Integer.toString(i), null,null);
		current.setNext(DNode2Add);   // add first DNode
		DNode2Add.setPrev(current);
		current=DNode2Add;
		llist.setTail(current);
		
		
	    }
	    System.out.println(llist.getTail().getPrev().getElement());
	    System.out.println(llist.getTail().getElement());
	    
	}
    }
    
    /**
     * Print all the elements of the list assuming that they are Strings
     */
    public void print() {
	/* Print the list */
	DNode current = llist; // point to the first DNode
	while (current != null) {
	    System.out.print((String)current.getElement() + " ");	
	    current = current.getNext(); // move to the next
	}
	System.out.println();	
    }

    public void deleteFirst() {
	if ( llist != null ) {
	    llist = llist.getNext();
	}
    }

    public void deleteLast() {
	if ( llist == null ) return; // no DNode
	DNode current = llist;
	if ( current == null ) { // only 1 DNode
	    llist = null;
	    return;
	}
	current = llist.getTail();
	current = current.getPrev();
	current.setNext(null);
	llist.setTail(current);

	return;
    }

    public void printEl(){
    	DNode current = llist; // point to the first DNode
	while (current != null) {
		String line = ""; 
	    try{
	    	line = "prev:" + (String)current.getPrev().getElement();
	    	line += " current:" + (String)current.getElement();
	    	line += " next:" + (String)current.getNext().getElement();
	    }catch(Exception e){
	    	line += "null";
	    }
	    System.out.println(line);

	    current = current.getNext(); // move to the next
	}
	current = llist.getTail();
	String words = "";
	try{
	    	words = "previous:" + (String)current.getPrev().getElement();
	    	words += " current:" + (String)current.getElement();
	    	words += " next:" + (String)current.getNext().getElement();
	    }catch(Exception e){
	    	words += "null";
	    }

	System.out.println(words);
    }

    // create and display a linked list
    public static void main(String [] args){
	/* Create the list */
	LinkList llist = new LinkList( 5 );
	/* Print the list */
	llist.print();
	llist.printEl();
	/* delete first and print */
	llist.deleteFirst();
	llist.print();
	/* delete last and print 5 times */
	for ( int i=0; i< 5; ++i ) {
	    llist.deleteLast();
	    llist.print();
	}
    }
}
