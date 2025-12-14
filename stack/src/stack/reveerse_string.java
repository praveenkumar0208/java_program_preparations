package stack;

import java.util.Stack;

public class reveerse_string {
	public static void main(String[] args) {
		String str="praveen";
		
		Stack<Character> stack=new Stack<Character>();
		
		char[] ch=str.toCharArray();
		
		for (int i = 0; i < ch.length; i++) {
			stack.push(ch[i]);
		}
		StringBuilder s=new StringBuilder();
		
		
		while(!stack.isEmpty()) {
			s.append(stack.pop());
		}
		System.out.println(s);
	}
}
