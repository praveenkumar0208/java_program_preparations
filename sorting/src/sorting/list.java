package sorting;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.TreeSet;

public class list {
public static void main(String[] args) {
	List<Integer> list= Arrays.asList(3,4,5,6,6,7,2,1);
	
	TreeSet<Integer> tree=new TreeSet<Integer>(list);
	
	tree.remove(tree.first());
	tree.remove(tree.first());
	System.out.println(tree.first());
	tree.remove(tree.last());
	tree.remove(tree.last());
	System.out.println(tree.last());
	
	List<Integer> unique=new ArrayList<Integer>();
	
	for(int num:list) {
		if(!unique.contains(num)) {
			unique.add(num);
		}
	}
	System.out.println(unique);
	
	Collections.sort(list);
	System.out.println(list);
	
	
	List<Integer> list1=new ArrayList<Integer>(new HashSet(list));
	System.out.println(list1);
	
}
}
