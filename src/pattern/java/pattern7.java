package pattern.java;

public class pattern7 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int n = 5;
		int star = 1;
		int space = n - 2;
		int row = 1;
		while (row <= n) {
			int i = 1;
			while (i <= star) {
				System.out.print("* ");
				i++;
			}
			int j = 1;
			while (j <= space) {
				if (row == n || row == 1) {
					System.out.print("* ");
					j++;
				} else {
					System.out.print("  ");
					j++;
				}
			}
			int k = 1;
			while (k <= star) {
				System.out.print("* ");
				k++;
			}
			row++;
			System.out.println();
		}

	}

}
