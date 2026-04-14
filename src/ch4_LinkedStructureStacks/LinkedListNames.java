package ch4_LinkedStructureStacks;

import java.util.LinkedList;

public class LinkedListNames {
    public static void main(String[] args) {
        LinkedList<String> names= new LinkedList<>();

        names.add("jibriil");
        names.add("fatima");
        names.add("cali");
        System.out.println("Initial list : "+ names);

        names.addFirst("xasan");
        names.addLast("muno");
        System.out.println("After addFirst and addLast: "+ names);

        System.out.println("First element: "+names.getFirst());
        System.out.println("Last element: "+ names.getLast());

        names.removeFirst();
        names.removeLast();
        System.out.println("After removing First Last: " + names);
    }
}