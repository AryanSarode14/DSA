package pattern.java;

import java.util.Scanner;

public class HollowDiamond {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		int rows = 1;
		int star = n / 2 + 1;
		int space = -1;
		while (rows <= n) {
			int i = 1;
			while (i <= star) {
				System.out.print("*\t");
				i++;

			}
			int j = 1;
			while (j <= space) {
				System.out.print("\t");
				j++;

			}
			int k = 1;
			if (rows == 1 || rows == n) {
				k = 2;
			}
			while (k <= star) {
				System.out.print("*\t");
				k++;
			}
			if (rows < n / 2 + 1) {
				space += 2;
				star--;
			} else {
				space -= 2;
				star++;
			}
			rows++;
			System.out.println();
		}
	}
}