package java8;

public class MiddleElementLinkedList {
    public static void main(String[] args) {
        Node head=new Node(1);
        head.next=new Node(7);
        head.next.next=new Node(10);
        head.next.next.next=new Node(12);

        Node middle=findMiddleNode(head);
        System.out.println(middle.data);

    }

    private static Node findMiddleNode(Node head) {
        Node slow=head;
        Node fast=head;

        while(fast!=null&&fast.next!=null){
            slow=slow.next;
            fast=fast.next.next;
        }
        return slow;
    }
}
