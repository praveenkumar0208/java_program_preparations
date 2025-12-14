package stream_api;

import java.util.Arrays;
import java.util.List;

public class remove_dup {
public static void main(String[] args) {
	List<Integer> list=Arrays.asList(1,2,2,4,4,5,5,6,6,6,4,4,4,3,3,2,211,2,3,4,5);
	
	list.stream().distinct().forEach(System.out::println);
}
}
