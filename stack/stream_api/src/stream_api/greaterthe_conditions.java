package stream_api;

import java.util.Arrays;
import java.util.List;

public class greaterthe_conditions {
public static void main(String[] args) {
List<Integer> list=Arrays.asList(23,54,1,3,5,56,86,13,3,7);

list.stream().filter(n->n>10).forEach(System.out::println);
}
}
