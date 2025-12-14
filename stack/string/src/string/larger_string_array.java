package string;

public class larger_string_array {
	public static void main(String[] args) {
			String[] s= {"praveen","priya","kanishka","asdfghjasdfghsdf","muthu","saravanan","asdfghjklo","sdkbn"};
			
			String largest=s[0];
			String secmax="";
			String max="";
			for(int i=0;i<s.length;i++) {
				if(s[i].length() >largest.length()) {
					largest=s[i];
				}
			}
			System.out.println(largest);
			System.out.println(largest.length());
			
			
			for(int i=0;i<s.length;i++) {
				if(s[i].length()>max.length()) {
					secmax=max;
					max=s[i];
				}else if(s[i].length() > secmax.length() ) {
					secmax=s[i];
				}
					
						
					
			}
			if(secmax.isEmpty()) {
				System.out.println("no");
			}else {
				System.out.println(secmax.length());
				System.out.println(secmax);
			}
			
	}
}
