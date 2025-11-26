package pattern.java;

import java.util.Scanner;

public class patternmagic {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		int rows = 1;
		int star = n;
		int space = -1;
		while (rows <= 2 * n - 1) {
			int i = 1;
			while (i <= star) {
				System.out.print("*");
				i++;
			}
			int j = 1;
			while (j <= space) {
				System.out.print(" ");
				j++;
			}
			int k = 1;
			if (rows == 1 || rows == n * 2 - 1) {
				k = 2;
			}
			while (k <= star) {
				System.out.print("*");
				k++;
			}
			if (rows < n) {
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