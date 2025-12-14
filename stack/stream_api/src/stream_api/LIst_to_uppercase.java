package stream_api;

import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.List;

public class LIst_to_uppercase {
public static void main(String[] args) {
	List<String> list=Arrays.asList("praveen","kumar","praa");
	
	
	list.stream().map(String::toUpperCase).forEach(System.out::println);
}
}
