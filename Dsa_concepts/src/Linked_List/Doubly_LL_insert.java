package Linked_List;

class ListNode{
    int data;
    ListNode next;
    ListNode back;

    public ListNode(int data1, ListNode next1, ListNode back1) {
        this.data = data1;
        this.next = next1;
        this.back = back1;
    }
    public  ListNode(int data1){
        this.data = data1;
        this.next=null;
        this.back=null;
    }

}

public class Doubly_LL_insert {
    public static ListNode arrayToLL(int[] arr){
        ListNode head= new ListNode(arr[0]);
        ListNode prev=head;
        for(int i=1;i<arr.length;i++){
            ListNode temp=new ListNode(arr[i],null,prev);
            prev.next=temp;
            prev=temp;
        }
        return head;

    }
    public static void traverse(ListNode head){
        ListNode temp=head;
        while(temp!=null){
            System.out.print(temp.data+" ");
            temp=temp.next;
        }
    }
    public static  ListNode insertfront(ListNode head, int val){
        ListNode newNode=new ListNode(val);
        newNode.next=head;
        head.back=newNode;
        newNode.back=null;
        return newNode;

    }
    public static ListNode insertAtEnd(ListNode head,int val){
        ListNode newNode=new ListNode(val);
        ListNode temp=head;
        while(temp.next!=null){
            temp=temp.next;
        }
        temp.next=newNode;
        newNode.back=temp;
        newNode.next=null;
        return head;
    }
    public static ListNode DeleteLastNode(ListNode head){
        if (head == null || head.next == null) {
            return null; // Return null if the list is empty or contains only one element
        }

        ListNode tail = head;
        while (tail.next != null) {
            tail = tail.next;
        }

        ListNode newtail = tail.back;

        newtail.next = null;
        tail.back = null;

        return head;
    }
    public static ListNode DeleteHead(ListNode head){
        if(head==null|| head.next==null){
            return null;
        }
        ListNode prev=head;
        head=head.next;
        head.back=null;
        prev.next=null;
        return head;

    }




    public static void main(String[] args) {
     int arr[]={1,2,3,4,5,6,7,8};
    ListNode head= Doubly_LL_insert.arrayToLL(arr);
       ListNode head1=Doubly_LL_insert.DeleteHead(head);
     Doubly_LL_insert.traverse(head1);
    }

}
