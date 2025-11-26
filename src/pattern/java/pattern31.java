package pattern.java;

public class pattern31 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int n = 5;
		int rows = 1;
		int star = n;
		while (rows <= n) {
			int i = 1;
			int a = n;
			while (i <= star) {
				if (a!=rows) {
					System.out.print(a+" ");
					i++;
				} else {
					System.out.print("* ");
					i++;
				}
				a--;
			}
			rows++;
			System.out.println();
		}

	}

}
