package employee_management;
import java.util.*;

public class list {
public static void main(String[] args) {
	List<String> list=new ArrayList<String>();
	list.add("a");
	list.add("b");
	list.add("c");
	list.add("d");
	
	Collections.reverse(list);
	System.out.println(list);
	
	
}
}
