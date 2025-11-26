package Recursion;

import java.util.*;

public class coinflip_wihtout_repe_of_H_twice {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		coin_flip(n, "");
	}

	public static void coin_flip(int n, String ans) {
		// TODO Auto-generated method stub
		if (n == 0) {
			System.out.println(ans);
			return;
		}
		if (ans.length() == 0 || ans.charAt(ans.length() - 1) != 'H') {
			coin_flip(n - 1, ans + "H");
		}
		coin_flip(n - 1, ans + "T");
	}

}
