package Strings;

import java.util.*;

public class non_repeating_character {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		while (n-- > 0) {
			String s = sc.next();

			repeating_element(s);
		}

	}

	public static void repeating_element(String s) { 
		char[] count = new char[26];
		for (int i = 0; i < s.length(); i++) {
			char ch=s.charAt(i);
			count[ch-97]++;
		}
		int index = -1;
		for (int i = 0; i < s.length(); i++) {
			if (count[s.charAt(i)-97] == 1) {
				index = i;
				System.out.println(s.charAt(i));
				break;
			}
		}
		if(index==-1) {
			System.out.println(-1);
		}
	}
}
