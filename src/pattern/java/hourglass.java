package pattern.java;

import java.util.*;

public class hourglass {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		int star = n * 2 + 1;
		int space = 0;
		int row = 1;
		int a = n;
		while (row <= n * 2 + 1) {
			int i = 1;
			while (i <= space) {
				System.out.print(" \t");
				i++;

			}
			int j = 1;
			int p = a;
			while (j <= star) {
				System.out.print(p + "\t");
				if (j <= star / 2) {
					p--;
				} else {
					p++;
				}
				j++;
			}
			if (row <= n) {
				star -= 2;
				space++;
				a--;
			} else {
				star += 2;
				space--;
				a++;
			}
			row++;
			System.out.println();
		}

	}

}
