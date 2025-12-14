package stream_api;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class even_number {
public static void main(String[] args) {
	List<Integer> list=Arrays.asList(1,2,3,4,5,6,7,8,9);
	list.stream().sorted().forEach(System.out::print);
	System.out.println();
	
	
	list.stream().filter(n->n%2==0).forEach(System.out::print);
}
}
