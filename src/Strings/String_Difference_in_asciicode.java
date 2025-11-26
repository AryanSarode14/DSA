package Strings;

import java.util.*;

public class String_Difference_in_asciicode {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		String s=sc.next();
		String ans="";
		for (int i = 0; i < s.length()-1; i++) {
			char ch=s.charAt(i);
			char ch1=s.charAt(i+1);
			int a=(int)ch1-(int)ch;
			ans+=ch;
			ans+=(int)a;
		}
		ans+=s.charAt(s.length()-1);
		System.out.println(ans);
	}

}
