package string;

public class remove_puntuation {
	public static void main(String[] args) {
		String s="!hi how are, : you:)";
		String res="";
		
		for(int i=0;i<s.length();i++) {
			char ch=s.charAt(i);
			
			if((ch>= 'A' && ch <='Z')||
				(ch>='a' &&ch<='z')||
				(ch>='0' && ch<='9')||
				ch==' '){
				res+=ch;
				}
			
		}
		System.out.println(res);
	}
}
