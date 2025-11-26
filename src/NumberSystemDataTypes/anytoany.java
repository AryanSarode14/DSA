package NumberSystemDataTypes;
import java.util.*;
public class anytoany {
	static int sum;
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		int b1=sc.nextInt();
		int b2=sc.nextInt();
		int n=sc.nextInt();
		System.out.println(decimaltob2(b2, n));
		
	}
	public static int b1todecimal(int b1,int n) {
		int rem;
		int mult = 0;
		while(n>0) {
			rem = n %10;
			anytoany.sum += rem * mult;	
			n/=10;
			mult += b1;
		}
		return anytoany.sum;
	}
	public static int decimaltob2(int b2,int n) {
		int rem;
		int temp = anytoany.sum;
		int sum1 = 0;
		int mult = 1;
		while(temp>0) {
			rem = temp % b2;
			sum1 += rem * mult;
			mult*=10;
			temp /= b2;
		}
		return sum1;
	}

}
