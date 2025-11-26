package Strings;
import java.util.*;

public class Remove_Duplicates {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		String s = sc.next();

		String ans = "";
		for (int i = 0; i < s.length() - 1; i++) {
			if (s.charAt(i) != s.charAt(i + 1)) {
				ans += s.charAt(i);
			} 
		}
		ans += s.charAt(s.length() - 1);
		System.out.println(ans);
	}

}
