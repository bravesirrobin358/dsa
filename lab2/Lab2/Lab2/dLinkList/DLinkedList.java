/*  CSI2114 Lab 2 - DLinkedList.java
 *  
 *  Class doubly linked list   
 *  
 *  by Jeff Souza
 *
 */

class DLinkedList {

    ListNode firstNode;
    ListNode lastNode;

    // Appends a node to the end of the list
    void AppendNode(ListNode nNode) {
        InsertNode(nNode,lastNode);
    }

    // Inserts a node into the list after pAfter
    void InsertNode(ListNode nNode, ListNode pAfter) {

      if(pAfter == lastNode){
        nNode.previous = pAfter;
        pAfter.next = nNode;
        lastNode= nNode;
      } else if (pAfter == firstNode){
        nNode.next = pAfter;
        pAfter.previous = nNode;
        firstNode = nNode;
      } else{
        ListNode current = pAfter.next;
        pAfter.next = nNode;
        nNode.previous = pAfter;
        nNode.next = current;
        current.previous = nNode;
      }
  	  

    }

    // Removes the specified node from the list
    void RemoveNode(ListNode nNode) {

  	  
        if(nNode == lastNode){
        nNode.previous.next = null;
        lastNode = nNode.previous;
        nNode = null;
      } else if (nNode == firstNode){
        firstNode = nNode.next;
        nNode.next.previous = null;
        nNode = null;
      } else{
        nNode.next.previous = nNode.previous;
        nNode.previous.next = nNode.next;
      }

  
    }

    // print the content of the list
    void print() {
        ListNode nNode = null;
        System.out.print("Current list: ");
        for (nNode = firstNode; nNode != null; nNode = nNode.next) {
            System.out.print(nNode.data +  " ");
        }
        System.out.println("");
    } 
  
}