package pattern.java;

import java.util.Scanner;

public class pascal {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		int rows = 0;
		int star = 1;
		while (rows < n) {
			int i = 1;
			int number=1;
			while (i <= star) {
				System.out.print(number+"\t");
				number = number * (star - i) / i;
				i++;
			}
			star++;
			rows++;
			System.out.println();
		}

	}

}
