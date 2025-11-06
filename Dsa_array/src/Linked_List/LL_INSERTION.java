package Linked_List;

import java.util.Arrays;
import java.util.List;

class Node{
        int data;
        Node next;
        Node(int data1,Node next1){
            this.data=data1;
            this.next=next1;
        }
        Node(int data1){
            this.data=data1;
            this.next=null;//for last node pointing to null

        }
    }
    public class LL_INSERTION {
    //1. inserting at the head
    public  static Node insertAtBegin(Node head, int val){
        Node newNode=new Node(val);
        newNode.next=head;
        head=newNode;
        return head;
    }
    //2. insert at the end
    public  static Node insertAtEnd(Node head, int val){
        Node newNode=new Node(val);
        Node temp=head;
        while(temp.next!=null){
            temp=temp.next;
        }
        temp.next=newNode;
        return head;
    }
    public  static void iterate(Node head){
        Node temp=head;

        while(temp!=null){
            System.out.print(temp.data+" ");

            temp=temp.next;

        }

    }
    public static void main(String[] args) {
        List<Integer> arr = Arrays.asList(12, 8, 5, 7);
        int val = 100;

        // Creating a linked list with initial elements from the array
        Node head = new Node(arr.get(0));
        head.next = new Node(arr.get(1));
        head.next.next = new Node(arr.get(2));
        head.next.next.next = new Node(arr.get(3));
        //inserting ate beginning
       Node temp= LL_INSERTION.insertAtEnd(head,89);
       LL_INSERTION.iterate(temp);

    }
}
