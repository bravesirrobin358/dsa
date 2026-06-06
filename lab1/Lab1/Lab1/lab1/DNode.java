/**
 * A simple DNode class for a singly-linked list.  Each DNode has a
 * reference to a stored element and a next DNode.
 * This class is based on the <code>DDNode</code> class by Roberto Tamassia.
 *
 * @author Jochen Lang
 */

public class DNode {
  private Object element;
  private DNode next;
  private DNode previous;
  private DNode tail;
  DNode() { this(null, null, null); }
    DNode(Object e, DNode n, DNode p) {
    element = e;
    next = n;
    previous = p;
  }
  public void setElement(Object newElem) { element = newElem; }
  public void setNext(DNode newNext) { next = newNext; }
  public Object getElement() { return element; }
  public DNode getNext() { return next; }
  public void setPrev(DNode newPrev) {previous = newPrev;}
  public DNode getPrev() {return previous;}
  public DNode getTail() {return tail;}
  public void setTail(DNode end) {tail = end;}
}