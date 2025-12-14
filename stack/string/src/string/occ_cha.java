package string;

public class occ_cha {
public static void main(String[] args) {
	String s="praveekumar";
	
	char[] ch=s.toCharArray();
	boolean[] visited=new boolean[ch.length];
	
	for(int i=0;i<ch.length;i++) {
		if(visited[i])
			continue;
		int count=1;
		for (int j = i+1; j < ch.length; j++) {
			if(ch[i]==ch[j]) {
				count++;
				visited[j]=true;
				
			}
		}
		System.out.print(ch[i]+" = "+ count);
		
	}
	
}
}
