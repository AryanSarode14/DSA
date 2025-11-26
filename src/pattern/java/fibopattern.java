package pattern.java;

import java.util.*;

public class fibopattern {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		int rows = 1;
		int star = 1;
		int a = 0;
		int b = 1;
		int sum;
		while (rows <= n) {
			int i = 1;
			while (i <= star) {
				if (i == 1 && rows == 1) {
					System.out.print(a + "\t");
					i++;
				} else if (i == 1 && rows == 2) {
					System.out.print(b + "\t");
					i++;

				} else {
					sum = a + b;

					System.out.print(sum + "\t");
					a = b;
					b = sum;
					i++;
				}
			}
			star++;
			rows++;
			System.out.println();
		}

	}

}
