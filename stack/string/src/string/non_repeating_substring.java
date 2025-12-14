package string;

public class non_repeating_substring {
public static void main(String[] args) {
	String s="abcabcbb";
	
	int[] l=new int[256];
	for(int i=0;i<256;i++) {
		l[i]=-1;
	}
	int max=0;
	int start=0;
	for(int i=0;i<s.length();i++) {
		char c=s.charAt(i);
		if(l[c]>=start) {
			start=l[c]+1;
		}
		l[c]=i;
		
		max=Math.max(max, i-start+1);
	}
	System.out.println(max);
}
}
