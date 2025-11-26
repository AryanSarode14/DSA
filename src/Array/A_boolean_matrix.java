package Array;
//
//import java.util.*;
//
//public class A_boolean_matrix {
//
//	public static void main(String[] args) {
//		// TODO Auto-generated method stub
//		Scanner sc = new Scanner(System.in);
//		int m = sc.nextInt();
//		int n = sc.nextInt();
//		int[][] arr = new int[m][n];
//		for (int i = 0; i < m; i++) {
//			for (int j = 0; j < n; j++) {
//				arr[i][j] = sc.nextInt();
//			}
//		}
//		mod_mat(arr);
//		for (int i = 0; i < arr.length; i++) {
//			for (int j = 0; j < arr[0].length; j++) {
//				System.out.print(arr[i][j] + " ");
//			}
//			System.out.println();
//		}
//	}
//
//	public static void mod_mat(int[][] arr) {
//		// TODO Auto-generated method stub
//		int[][] temp = new int[arr.length][arr[0].length];
//		for (int i = 0; i < arr.length; i++) {
//			for (int j = 0; j < arr[0].length; j++) {
//				if (arr[i][j] == 1) {
//					for (int k = i; k < arr.length; k++) {
//						temp[i][k] = 1;
//					}
//					for (int k = j; k < arr.length; k++) {
//						temp[k][j] = 1;	
//					}
//				}
//			}
//		}
//		for (int i = 0; i < temp.length; i++) {
//			for (int j = 0; j < temp[0].length; j++) {
//				arr[i][j] = temp[i][j];
//			}
//		}
//	}
//
//}
import java.util.Scanner;

public class A_boolean_matrix {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int A = sc.nextInt();
        System.out.println(sqrt(A));
    }

    public static int sqrt(int A) {
        if (A == 0 || A == 1) {
            return A;
        }

        long start = 1, end = A, ans = 0;

        while (start <= end) {
            long mid = (start + end) / 2;
            
            // If mid*mid is equal to A, then mid is the square root
            if (mid * mid == A) {
                return (int) mid;
            }
            
            // If mid*mid is less than A, update the answer and search in the right half
            if (mid * mid < A) {
                start = mid + 1;
                ans = mid;
            } 
            // If mid*mid is greater than A, search in the left half
            else {
                end = mid - 1;
            }
        }
        return (int) ans;
    }
}

