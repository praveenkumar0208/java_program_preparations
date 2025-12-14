package searching;

public class linear_search {
public static void main(String[] args) {
	int[] arr= {3,2,4,5,7,9,6};
	int target=9;
	
	for (int i = 0; i < arr.length; i++) {
		if(arr[i]==target) {
			System.out.println("Index number of target " + target+ " is :"+ i);
		}
	}
}
}
