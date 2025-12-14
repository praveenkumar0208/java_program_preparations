package string;

public class count_char {
public static void main(String[] args) {
	String s="aaabbbbbccccc";
	int count=1;
	
	StringBuilder sb=new StringBuilder();
	
	for(int i=1;i<s.length();i++) {
		
		
		if(s.charAt(i)==s.charAt(i-1)) {
			count++;
		}else {
			sb.append(s.charAt(i-1)).append(count);
			count=1;
		}
	}
	sb.append(s.charAt(s.length()-1)).append(count);
	System.out.println(sb);
}
}
