package pattern.java;

public class pattern25 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int n = 5;
		int star = 1;
		int space = n - 1;
		int row = 1;
		int a=1;
		while (row <= n) {
			int i = 1;
			while (i <= space) {
				System.out.print(" \t");
				i++;
			}
			int j = 1;
			while (j <= star) {
				System.out.print(a+"\t");
				j++;
				a++;
			}
			star += 2;
			space--;
			row++;
			System.out.println();
		}

	}

}
