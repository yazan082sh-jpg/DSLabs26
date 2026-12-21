package SinglyLinkedList;

public class Main {
    public static void main(String[] args) {
        SinglyLinkedList<Integer> slist=new SinglyLinkedList<Integer>();
        slist.addFirst(10);
        slist.addFirst(20);
        slist.addFirst(30);
        slist.addFirst(40);
        slist.addLast(90);
        slist.addLast(70);
        slist.addLast(100);
        slist.removeFirst();
        System.out.println(slist.getFirst());
        slist.removeLast();
        System.out.println(slist.getLast());
        slist.display();
    }
}
