package Recursion;

import java.util.*;

public class coin_combination {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[] coin = { 2, 3, 5 };
		int amount = 8;
		List<Integer> ll = new ArrayList<>();
		Combination(coin, amount, "", 0);

	}

	public static void Combination(int[] coin, int amount, String ans, int idx) {
		// TODO Auto-generated method stub
		if (amount == 0) {
			System.out.println(ans);
			return;
		}
		for (int i = idx; i < coin.length; i++) {
			if (amount >= coin[i]) {
				Combination(coin, amount - coin[i], ans + coin[i], i);
			}
		}
	}

}
