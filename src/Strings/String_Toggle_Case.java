package Strings;

import java.util.*;

public class String_Toggle_Case {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		String s = sc.next();

		String ans = "";
		for (int i = 0; i < s.length(); i++) {
			char ch = s.charAt(i);
			if (Character.isUpperCase(ch)) {
				ans+=Character.toLowerCase(ch);
			}

			else if(Character.isLowerCase(ch)) {
				ans+=Character.toUpperCase(ch);
			}
			else {
				ans+=ch;
			}
		}
		System.out.println(ans);
	}

}
