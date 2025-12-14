package string;

public class Extract_string {
public static void main(String[] args) {
	String s="hello [world";
	String str="";
	for(int i=0;i<s.length();i++) {
	while(s.charAt(i)!='[' && s.charAt(i)!=']') {
		str+=s.charAt(i);
	}
}
	System.out.println(str);
}
}
