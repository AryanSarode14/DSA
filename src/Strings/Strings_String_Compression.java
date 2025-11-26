package Strings;

import java.util.*;

public class Strings_String_Compression {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		String str = sc.next();
		compress(str);
	}

	public static void compress(String str) {
		// TODO Auto-generated method stub
		int count = 1;
		for (int i = 0; i < str.length() -1; i++) {
			if (str.charAt(i) != str.charAt(i + 1)) {
				if (count <= 1) {
					System.out.print(str.charAt(i));
				}
				else if (count >= 1) {
					System.out.print(str.charAt(i) + "" + (count));
					count = 1;
				}

			} else {
				count++;
			}
		}
		if (count <= 1) {
			System.out.print(str.charAt(str.length() - 1));
		}
		else if (count >= 1) {
			System.out.print(str.charAt(str.length() - 1) + "" + (count));
		}
	}

}
