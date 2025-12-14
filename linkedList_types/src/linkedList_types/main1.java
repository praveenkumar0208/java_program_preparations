package linkedList_types;

public class main1 {
	public static void main(String[] args) {
		linkedlist list=new linkedlist();
		
		list.insert(3);
		list.insert(7);
		list.insert(30);
		list.insert(40);
		
		list.display();
		
		int res=list.sum();
		System.out.println(res);
		
		
		list.prime();
		list.display();
	}
}
