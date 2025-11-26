package pattern.java;

public class pattern29 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int n = 5;
		int star = 1;
		int space = n - 1;
		int row = 1;
		int a = 1;
		while (row <= n) {
			int i = 1;
			while (i <= space) {
				System.out.print("  ");
				i++;
			}
			int j = 1;
			while (j <= star) {
				if (j == 1 || j == star) {
					System.out.print(a + " ");
					j++;
				} else {
					System.out.print("0 ");
					j++;
				}
			}
			star += 2;
			space--;
			row++;
			a++;
			System.out.println();
		}

	}

}
