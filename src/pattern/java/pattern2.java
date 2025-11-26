package pattern.java;

public class pattern2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int n = 5;
		int star = 1;
		int rows = 1;
		while (rows <= n) {
			int i = 1;
			while (i <= star) {
				System.out.print("* ");
				i++;
			}
			star++;
			rows++;
			System.out.println();
		}

	}

}
