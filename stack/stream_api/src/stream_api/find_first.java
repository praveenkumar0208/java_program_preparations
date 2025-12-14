package stream_api;

import java.util.Arrays;
import java.util.List;

public class find_first {
public static void main(String[] args) {
List<Integer> list=Arrays.asList(1,2,3,4,5,6,7,8,9);

	
list.stream().findFirst();
System.out.println(list.getFirst());
}
}

