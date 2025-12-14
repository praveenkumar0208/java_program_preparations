package linkedList_types;



class Nodes{
	int data;
	Nodes next;
	
	public Nodes(int data) {
		this.data=data;
		this.next=null;
	}
}
public class linklist {
	
	Nodes head;
	
	void inser(int data) {
		Nodes n=new Nodes(data);
		if(head==null) {
			head=n;
			return;
		}
		Nodes current=head;
		while(current.next!=null) {
			current=current.next;
		}
		current.next=n;
	}
	
	void rever() {
		Nodes current=head;
		Nodes prev=null;
		Nodes n=null;
		
		while(current!=null) {
			n=current.next;
			current.next=prev;
			prev=current;
			current=n;
			
		}
		head=prev;
	}

	void display1() {
		Nodes current=head;
		while(current!=null) {
			System.out.print(current.data +" - ");
			current=current.next;
		}
		System.out.println("null");
		
	}
}
