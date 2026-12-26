package SinglyLinkedList;

public class Main {
    public static void main(String[] args) {
        SinglyLinkedList<String> slist=new SinglyLinkedList<String>();
        slist.addFirst("a");
        slist.addFirst("b");
        slist.addFirst("c");
        slist.addLast("q");
        slist.addLast("z");
        slist.removeFirst();
        slist.removeLast();

        System.out.println(slist.getFirst());
        System.out.println(slist.getLast());

        slist.display();

    }
}
