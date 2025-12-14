package stream_api;

import java.util.Arrays;
import java.util.List;

public class check_even {
public static void main(String[] args) {
	List<Integer> list= Arrays.asList(1,2,3,4,5,6,7);
	
	boolean res=list.stream().anyMatch(n->n%2==0);
	
	System.out.println(res);
}
}
