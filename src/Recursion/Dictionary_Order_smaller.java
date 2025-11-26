package Recursion;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Scanner;

public class Dictionary_Order_smaller {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		String str = sc.next();
		ArrayList<String> al = new ArrayList<>();
		perm(str, "", al);
		String[] arr = al.toArray(new String[0]);
		Arrays.sort(arr);

		boolean check = true;
		for (int i = 0; i < arr.length; i++) {
			String word = arr[i];
			if (str.equals(arr[i])) {
				check = false;
				break;
			}
			if (check) {
				System.out.println(word);
			}
		}
	}

	public static void perm(String str, String ans, ArrayList<String> al) {

		if (str.length() == 0) {
			if (ans.compareTo(str) > 0) {
				al.add(ans);

			}
			return;
		}
		for (int i = 0; i < str.length(); i++) {
			char ch = str.charAt(i);
			String s1 = str.substring(0, i);
			String s2 = str.substring(i + 1);
			perm(s1 + s2, ans + ch, al);
		}
	}
}
