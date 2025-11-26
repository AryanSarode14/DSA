package NumberSystemDataTypes;

import java.util.*;

public class oddevendelhi {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		for (int i = 1; i <= n; i++) {
			int no = sc.nextInt();
			int even = 0, odd = 0;
			int temp = no;
			while (temp > 0) {
				int rem = temp % 10;
				if (rem % 2 == 0) {
					even = even + rem;
				} else {
					odd = odd + rem;
				}
				temp = temp / 10;
			}
			if (even % 4 == 0 || odd % 3 == 0) {
				System.out.println("Yes");
			} else {
				System.out.println("No");
			}
		}
	}

}
