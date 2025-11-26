package Recursion;

public class Print_Reverse_Number {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int n=5;
		print_decreasing(n);
	}

	private static void print_decreasing(int n) {
		// TODO Auto-generated method stub
		if(n==0) {
			return;
		}
		System.out.println(n); //decreasing ke liye pehle print
		print_decreasing(n-1);
		//System.out.println(n); //inccreasing ke liye baadme print
		
	}
	

}
