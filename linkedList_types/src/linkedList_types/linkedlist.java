package linkedList_types;



class Node{
	int data;
	Node next;
	
	public Node(int data) {
		this.data=data;
		this.next=null;
	}
}
public class linkedlist {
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
int total=0;
int sum() {
	
	Node current=head;
	while(current!=null) {
		total+=current.data;
		current=current.next;
		
	}
	return total;
}

boolean isprime(int num) {
	if(num==0 || num==1) {
		return false;
	}
	for(int i=2;i<num/2;i++) {
		if(num%i==0) {
			return false;
		}
		
	}
	return true;
}

void prime() {
	Node current=head;
	while(current!=null) {
		if(isprime(current.data)) {
			System.out.print(current.data + "-");
			
		}
		current=current.next;
		
	}
	System.out.println();
}
void display() {
	Node current=head;
	while(current!=null) {
		System.out.print(current.data +" ");
		current=current.next;
	}
	System.out.println("null");
}

}
