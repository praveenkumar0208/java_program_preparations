package string;

public class non_repeating_character {
	public static void main(String[] args) {
		String s="swiss";
		s=s.toLowerCase();
		boolean yes=false;
		for(int i=0;i<s.length();i++) {
			char ch=s.charAt(i);
			if(ch==' ') {
				continue;
			}
			int count=0;
			
			for(int j=0;j<s.length();j++) {
				if(s.charAt(j)==ch) {
					count++;
				}
			}
			
			if(count==1) {
				System.out.println(ch);
				yes=true;
				break;
				
				
				
				
				
				
			}
		}
		if(!yes) {
			System.out.println("not");
		}
		
	}
}
