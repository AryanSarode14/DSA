package lec_1;

import java.util.*;

public class age {
	public static void main(String args[]) {
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		int rows = 1;
		int star = 1;
		int space = n - 2;
		int ch = 65;
		int a = 65;
		while (rows <= n) {
			int i = 1;
			while (i <= star) {
				System.out.print("* ");
				i++;
			}
			int j = 1;
			while (j <= space) {
				if (rows == 1 || rows == n) {
					System.out.print("* ");
				} else {
					a = (a - 65) % 26 + 65;
					System.out.print((char) a + " ");
					a++;
				}
				j++;
			}
			int k = 1;
			while (k <= star) {
				System.out.print("* ");
				k++;
			}
			rows++;
			System.out.println();
		}
	}
}
