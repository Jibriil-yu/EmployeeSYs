package ch4_LinkedStructureStacks;

import java.util.LinkedList;

public class LinkedListNum {
        public static void main(String[] args) {
            LinkedList<Integer> num= new LinkedList<>();

            num.add(10);
            num.add(20);
            num.add(40);
            System.out.println("Initial list : "+ num);

            num.addFirst(40);
            num.addLast(50);
            System.out.println("After addFirst and addLast: "+ num);

            System.out.println("First element: "+num.getFirst());
            System.out.println("Last element: "+ num.getLast());
            num.get(1);
            num.removeFirst();
            num.removeLast();
            System.out.println("After removing First Last: " + num);

//            System.out.println(num.isEmpty());c vbnkfjgr6bgnhmkl,
        }
    }

