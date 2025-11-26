package pattern.java;

import java.util.*;

public class Rhombus {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		int rows = 1;
		int star = 1;
		int space = n - 1;
		int a = 1;
		while (rows <= 2 * n - 1) {
			int i = 1;
			while (i <= space) {
				System.out.print("\t ");
				i++;

			}
			int j = 1;
			int p = a;
			while (j <= star) {
				System.out.print(p + "\t ");
				if(j<=star/2) {
					p++;
				}
				else
				{
					p--;
				}
				j++;
			}
			if (rows < n) {
				star += 2;
				space--;
				a++;
			} else {
				star -= 2;
				space++;
				a--;
			}
			rows++;
			System.out.println();
		}

	}

}
