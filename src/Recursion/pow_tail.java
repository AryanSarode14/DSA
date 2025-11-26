package Recursion;

public class pow_tail {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int a = 3;
		int b = 5;
		System.out.println(pow(a, b, 1));
	}

	private static int pow(int a, int b, int ans) {
		// TODO Auto-generated method stub
		if (b == 0) {
			return ans;
		}
		return pow(a, b - 1, ans * a);
	}

}
