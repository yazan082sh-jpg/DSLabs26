package CirculerLinkedList;

public class Main {
    public static void main(String[] args) {
        CirculerLinkedList<String> clist= new CirculerLinkedList<String>();
        clist.addFirst("Shahd");
        clist.addFirst("Alaa");
        clist.addFirst("Yazan");
        clist.addLast("Hussein");
        clist.addLast("Karam");
        clist.addLast("Majd");
        clist.addLast("Aml");
        clist.removeFirst();
        clist.removeLast();
        System.out.println(clist.getFirst());
        System.out.println(clist.getLast());
        clist.display();


        clist.rotate();
        clist.display();

    }
}
