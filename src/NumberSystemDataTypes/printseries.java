package NumberSystemDataTypes;

import java.util.*;

public class printseries {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		int n1 = sc.nextInt();
		int n2 = sc.nextInt();
		int n = 1;
		int i = 1;
		while (i <= n1) {
			int a = 3 * n + 2;
			if (a % n2 != 0) {
				System.out.println(a);
				i++;
			}
			n++;
		}
	}

}
