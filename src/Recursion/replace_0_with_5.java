package Recursion;
import java.util.*;
public class replace_0_with_5 {
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		String str =sc.next();
		replace(str,"");
	}

	public static void replace(String str, String ans) {
		if (str.length() == 0) {
			System.out.println(ans);
			return;
		}
		char ch = str.charAt(0);
		if (ch == '0') {
			ch = '5';
		}
		replace(str.substring(1), ans + ch);
	}

}
