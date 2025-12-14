package stream_api;

import java.util.Arrays;
import java.util.List;

public class max_value {
public static void main(String[] args) {
	List<Integer> list=Arrays.asList(1,2,3,4,5,6,7,3,7,7,34,3,4,2,2,4,5,56,666,4,4,2);
	
	
	int max=list.stream().max(Integer::compare).get();
	
	int min=list.stream().min(Integer::compare).get();
	
	System.out.println(min);
	System.out.println(max);
}
}
