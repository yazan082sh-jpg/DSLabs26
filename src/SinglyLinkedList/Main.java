package SinglyLinkedList;

public class Main {
    public static void main(String[] args) {
        SinglyLinkedList<Integer> slist=new SinglyLinkedList<Integer>();
        slist.addFirst(10);
        slist.addFirst(20);
        slist.addFirst(30);
        slist.addFirst(40);
        System.out.println(slist.getFirst());
        System.out.println(slist.getLast());
    }
}
