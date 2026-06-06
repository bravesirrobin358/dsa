public class LinkedStack<D> implements Stack<D> {

  private static class Elem<T> {
    private T value;
    private Elem<T> next;
    private Elem<T> prev;

    private Elem(T value, Elem<T> next, Elem<T> prev) {
      this.value = value;
      this.next = next;
      this.prev = prev;
    }
  }

  private Elem<D> front;
  private Elem<D> rear;

  public LinkedStack() {
    front = rear = null;
  }

  public boolean isEmpty() {
    return front == null;
  }

  public void push(D newElement) {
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
  }

  public D dequeue() {

    if (isEmpty()) {
      throw new IllegalStateException("Dequeue method called on an empty queue");
    }

    D returnedValue;
    returnedValue = front.value;

    if (front.next == null) {
      front = rear = null;
    } else {
      front = front.next;
    }
    return returnedValue;
  }

  public String toString() {

    StringBuffer returnedValue = new StringBuffer("[");

    if (!isEmpty()) {
      Elem<D> cursor = front;
      returnedValue.append(cursor.value);
      while (cursor.next != null) {
        cursor = cursor.next;
        returnedValue.append(", " + cursor.value);
      }
    }

    returnedValue.append("]");
    return returnedValue.toString();

  }
}
