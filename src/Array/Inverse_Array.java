package Array;
import java.util.*;
public class Inverse_Array {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		int n = sc.nextInt();
		int[] arr=new int[n];
		for (int i = 0; i < arr.length; i++) {
			arr[i] = sc.nextInt();
		}
		inverse(arr);
		for (int i = 0; i < arr.length; i++) {
			System.out.print(arr[i]+" ");
		}
	}
	public static void inverse(int [] arr) {
		int a = 1;
		int[] inv=new int[arr.length];
		for (int i = 0; i < arr.length; i++) {
			int temp=arr[i];
			inv[temp]=i;
		}
		for (int i = 0; i < inv.length; i++) {
			arr[i]=inv[i];
		}
	}

}
