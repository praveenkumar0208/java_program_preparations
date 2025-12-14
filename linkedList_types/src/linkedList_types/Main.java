package linkedList_types;

public class Main {
	public static void main(String[] args) {
		singly_linkedList s=new singly_linkedList();
		
		s.insert(10);
		s.insert(20);
		s.insert(30);
		s.insert(40);
		System.out.println("original");
		s.display();
		System.out.println("reverse");
		s.reverse();
		s.display();
	}
}
