package org.example.auctionsystem;

import java.util.Comparator;

public class Sorting {

    //sorts the list
    public static <T> void mergeSort(LinkedList<T> list, Comparator<T> c){
        list.setHead(sort(list.getHead(), c));
    }

    //split list in half, sort both sides, merge them
    private static <T> Node<T> sort(Node <T> head, Comparator<T> c){
        //base case
        if(head == null || head.getNext() == null) return head;
        // find middle
        Node<T> slow = head;
        Node<T> fast = head.getNext();
        while(fast != null && fast.getNext() != null){
            slow = slow.getNext();
            fast = fast.getNext().getNext();
        }
        //cut list into two
        Node<T> secondHalf = slow.getNext();
        slow.setNext(null);

        return merge(sort(head, c), sort(secondHalf, c), c);
    }
    //merge two halves together
    private static <T> Node <T> merge(Node<T> a, Node<T> b, Comparator<T> c){
        Node<T> start = new Node<>(null); //this one is a placeholder
        Node<T> last = start;
        while(a != null && b != null){
            if(c.compare(a.getData(), b.getData()) <= 0){
                last.setNext(a);
                a = a.getNext();
            } else{
                last.setNext(b);
                b = b.getNext();
            }
            last = last.getNext();
        }
        last.setNext(a != null ? a : b); //attach whatevers left
        return start.getNext();
    }


}
