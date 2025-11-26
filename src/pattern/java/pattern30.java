package pattern.java;

public class pattern30 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int n = 5;
		int rows = 1;
		int star = n;
		while (rows <= n) {
			int i = 1;
			int a = n;
			while (i <= star) {
				System.out.print(a + " ");
				i++;
				a--;
			}
			rows++;
			System.out.println();
		}

	}

}
