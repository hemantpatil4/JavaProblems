



class Node{
    int data;
    Node next;
    Node(int data){
        this.data  =data;
        this.next=null;
    }
}

class LinkedListCustom{
    Node head;
    public void addAtLast(int data){
        Node nn=new Node(data);
        if(head==null){
            head=nn;
            return;
        }
        Node temp=head;
        while(temp.next!=null){
            temp=temp.next;
        }
        temp.next=nn;
    }

    public void removeAtLast(){
        if(head==null){
            return;
        }
        if(head.next==null){
            head=null;
            return;
        }
        Node temp=head;
        while(temp.next.next!=null){
            temp=temp.next;
        }
        temp.next=null;
    }

    public void display(){
        Node temp=head;

        while(temp!=null){
            System.out.println(temp.data);
            temp=temp.next;

        }
    }
}

public class Main {
    public static void main(String[] args) {
        Integer a=300;
        Integer b=300;

        System.out.print(a==b);

        Integer a2=127;
        Integer b2=127;

        System.out.print(a2==b2);
    }
}