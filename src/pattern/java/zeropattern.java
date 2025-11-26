package pattern.java;

import java.util.*;

public class zeropattern {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		int star = 1;
		int rows = 1;
		while (rows <= n) {
			int i = 1;
			while (i <= star) {
				if (i == rows || i==1) {
					System.out.print(rows + "\t");
					i++;
				} else {
					System.out.print("0\t");
					i++;
				}

			}
			star++;
			rows++;
			System.out.println();
		}

	}

}
