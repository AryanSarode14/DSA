package pattern.java;

import java.util.Scanner;

public class r4 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		int rows = 1;
		int star = 1;
		while(rows<=n) {
			int i=1;
			while(i<=star) {
				System.out.print("*");
				i++;
			}
			star++;
			rows++;
			System.out.println();
		}

	}

}
