package pattern.java;

import java.util.*;

public class sidearrow {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		int star = 1;
		int space1 = n - 1;
		int space2 = -1;
		int rows = 1;
		int s=1;
		while (rows <= n) {
			int i=1;
			while (i <= space1) {
				System.out.print("  ");
				i++;
			}
			int j = 1;
			while (j <= star) {
				System.out.print(s+" ");
				j++;
				s--;
			}
			int a = 1;
			while (a <= space2) {
				System.out.print("  ");
				a++;
			}
			int b = 1;
			if (rows == 1 || rows == n) {
				b = 2;
				s++;
			}
			while (b <= star) {
				s++;
				System.out.print(s+" ");
				b++;
			}
			if (rows <= n / 2) {
				star++;
				space1 -= 2;
				space2 += 2;
				s++;
			} else {
				star--;
				space1 += 2;
				space2 -= 2;
				s--;
			}
			rows++;
			System.out.println();
		}

	}
}
