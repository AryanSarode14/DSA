package Strings;

import java.util.*;

public class Max_Frequency_Character {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		String s = sc.next();

		max_frq(s);
	}

	public static void max_frq(String s) {
		// TODO Auto-generated method stub
		char[] arr = new char[26];

		for (int i = 0; i < s.length(); i++) {
			char ch = s.charAt(i);
			arr[ch - 97]++;
		}

		int max_i = 0;
		for (int i = 0; i < arr.length; i++) {
			if (arr[i] > arr[max_i]) {
				max_i = i;
			}
		}

		char ch = (char) (max_i + 97);
		System.out.println(ch);
	}

}
