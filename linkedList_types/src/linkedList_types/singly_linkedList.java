package linkedList_types;


class Node2{
	int data;
	Node next;
	
	Node2(int data){
		this.data=data;
		this.next=null;
	}
}

public class singly_linkedList {
	Node head;
	
	void insert(int data) {
		
		Node node=new Node(data);
		if(head==null) {
			head=node;
			return;
		}
		Node current=head;
		while(current.next!=null) {
			current=current.next;
		}
		current.next=node;
		
	}
	void reverse() {
		Node current=head;
		Node prev=null;
		Node next=null;
		
			while(current!=null){
			next=	current.next;
			current.next=prev;
			prev=current;
			current=next;
			}
			head=prev;
		
	}
		void display() {
			Node current=head;
				while(current!=null) {
					System.out.print(current.data	+" -> ");
					current=current.next;
				}
		System.out.println("null");
		}
		
	}



