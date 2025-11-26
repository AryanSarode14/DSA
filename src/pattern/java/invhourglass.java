package pattern.java;

import java.util.*;

public class invhourglass {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		int rows = 1;
		int space = 2 * n - 1;
		int star = 1;
		while (rows <= 2 * n + 1) {
			int i = 0;
			int a = n;
			while (i < star) {
				System.out.print(a + " ");
				i++;
				a--;
			}
			int j = 1;
			while (j <= space) {
				System.out.print(""
						+ "  ");
				j++;
			}
			int k = 1;
			if (rows == n + 1) {
				k = 2;
			}
			a = n - i + 1;
			while (k <= star) {
				if (a==0) {
					a++;
				}
				System.out.print(a + " ");
				k++;
				a++;
			}
			if (rows <= n) {
				space -= 2;
				star++;
			} else {
				space += 2;
				star--;
			}
			rows++;
			System.out.println();
		}
	}
}
