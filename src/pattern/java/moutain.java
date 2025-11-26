package pattern.java;

import java.util.*;

public class moutain {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		int rows = 1;
		int space = 2 * n - 3;
		int star = 1;
		while (rows <= n) {
			int a=1;
			int i = 1;
			while (i <= star) {
				System.out.print(a + " ");
				i++;
				a++;
			}
			int j = 1;
			while (j <= space) {
				System.out.print("  ");
				j++;
			}
			int k = 1;
			if (rows == n) {
				k = 2;
			}
			int val=rows;
			if(rows==n) {
				val=rows-1;
			}

			while (k <= star) {
				System.out.print(val + " ");
				k++;
				val--;
			}
			space -= 2;
			star++;
			rows++;
			System.out.println();
		}
	}
}
