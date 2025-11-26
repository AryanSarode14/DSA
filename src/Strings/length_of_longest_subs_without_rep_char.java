package Strings;
import java.util.*;
public class length_of_longest_subs_without_rep_char {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		String s=sc.next();
		
		find_subs(s);
	}

	public static void find_subs(String s) {
		// TODO Auto-generated method stub
		char[] ch=new char[26];
		for (int i = 0; i < s.length(); i++) {
			for (int j = 0; j < s.length(); j++) {
				if(ch[s.charAt(j)]) {
					
				}
			}
		}
	}

}
