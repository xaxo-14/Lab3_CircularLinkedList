package CircularLinkedList;

public class CircularLinkedList<E> {
 private Node<E> tail=null;
 private int size=0;

public int size(){
        return size;
    }
public boolean isEmpty(){
        return size()==0;
    }
public void addFirst(E element){
    if(isEmpty()) {
        Node<E> newNode = new Node(element, null);
        tail=newNode;
        newNode.setNext(tail);
    }
    else{
        Node<E> newNode = new Node(element, tail.getNext());
        tail.setNext(newNode);
    }
    size++;
}
public void addLast(E element){
    addFirst(element);
    tail=tail.getNext();

}
public E getFirst()  {
    if (isEmpty())return null;
   return tail.getNext().getElement();

}
public E getLast()  {
        if (isEmpty())return null;
        return tail.getElement();

    }
public E removeFirst(){
    if (isEmpty())return null;
    E delete= tail.getNext().getElement();





    return delete;
}
class Node<E>{
    private E element;
    private Node<E> next;

    public Node(E element, Node<E> next) {
        this.element = element;
        this.next = next;
    }

    public E getElement() {
        return element;
    }

    public void setElement(E element) {
        this.element = element;
    }

    public Node<E> getNext() {
        return next;
    }

    public void setNext(Node<E> next) {
        this.next = next;
    }
}

}
