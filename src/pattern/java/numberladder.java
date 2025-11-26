package pattern.java;
import java.util.*;
public class numberladder {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int n = sc.nextInt();
		int star = 1;
		int rows = 1;
		int a=1;
		while (rows <= n) {
			int i = 1;
			while (i <= star) {
				System.out.print(a+"\t ");
				i++;
				a++;
			}
			star++;
			rows++;
			System.out.println();
		}

	}

}
