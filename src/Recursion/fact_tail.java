package Recursion;

public class fact_tail {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int n = 5;
		System.out.println(fac(n, 1));
	}

	private static int fac(int n, int ans) {
		// TODO Auto-generated method stub
		if (n == 0) {
			return ans;
		}
		return fac(n - 1, ans * n);
	}

}
