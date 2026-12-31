package org.example.auctionsystem;

import java.io.Serializable;

public class LinkedList<T> implements Serializable {

    private static final long serialVersionID = 1L;

    private Node<T> head;
    private int size;

    public LinkedList(){
        head = null;
        size=0;
    }

    public Node<T> getHead(){
        return head;
    }

    public void setHead(Node<T> head) {
        this.head = head;
    }

    public int getSize(){
        size =0;
        Node<T> current = head;
        if(current==null){
            return size;
        }
        else {
            while(current!=null){
                size++;
                current = current.getNext();
            }
        }
        return size;
    }

    public void add(T data){
        Node<T> newNode= new Node<>(data);

        if(head==null){
            head = newNode;
        }
        else{
            Node<T> current = head;

            while(current.getNext()!=null){
                current=current.getNext();
            }
            current.setNext(newNode);
        }
        size ++;
    }

    public void remove(T data){
        Node<T> current = head;
        while(current!=null){
            if(head.getData()==data){
                if(head.getNext()==null){
                    head = null;
                }
                else{
                    head = head.getNext();
                }

            }
            if(current.getNext()!=null){
                if(current.getNext().getData()==data){
                    current.setNext(current.getNext().getNext());
                }
            }

            current=current.getNext();
        }
    }

    public T get(int i){
        Node<T> current = head;
        int count = 0;
        while(current!=null){
            if(count==i){
                return current.getData();
            }
            else{
                count++;
                current=current.getNext();
            }
        }
        return current.getData();
    }

    public void getAll(LinkedList<T> results) {
        Node<T> current = head;

        while (current != null) {
            results.add(current.getData());
            current = current.getNext();
        }
    }



    public String listElements(){
        String result = "";
        Node<T> current = head;

        while(current!=null){
            result += current.getData();

            if(current.getNext()!=null){
                result += ", ";
            }
            current = current.getNext();
        }
        return result;
    }

    public String listObjectElements() {
        String result = "";
        Node<T> current = head;
        int index = 0;

        while (current != null) {
            result += index + ": " + current.getData().toString() + "\n";

            current = current.getNext();
            index++;
        }

        return result;
    }

    public void reset(){
        head=null;
        head.setNext(null);
        size =0;
    }




}
