package pattern.java;

import java.util.*;

public class hollowrhombus {
	public static void main(String args[]) {
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		int row = 1;
		int sp1 = n - 1;
		int star = n;
		int sp2 = n - 2;
		while (row <= n) {
			int i = 1;
			while (i <= sp1) {
				System.out.print(" ");
				i++;
			}

			if (row == 1 || row == n) {
				int j = 1;
				while (j <= star) {
					System.out.print("*");
					j++;
				}
			} else {
				System.out.print("*");
			}
			int k = 1;
			while (k <= sp2) {
				System.out.print(" ");
				k++;
			}
			if (row == 1 || row == n) {
				int l = 1;
				System.out.print("");
				l++;
			} else {
				System.out.print("*");
			}
			sp1--;
			row++;
			System.out.println();
		}
	}
}
