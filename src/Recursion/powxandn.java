package Recursion;

public class powxandn {
	
	public static void main(String [] args) {
		System.out.println(myPow(2,2147483647));
	}

	public static double myPow(double x, int n) {
		if (n == 0) {
			return 1;
		}
		if(n<0) {
			return 1 / myPow(x, -n);
		}
		return x * myPow(x, n-1);
	}
}
