package NumberSystemDataTypes;
import java.util.*;
public class gcd {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		int n1=sc.nextInt();
		int n2=sc.nextInt();
		int small;
		int gcd = 0;
		if(n1<n2) {
			small = n1;
		}
		else {
			small = n2;
		}
		for(int i=1;i<small+1;i++) {
			if(n1%i==0 && n2%i==0) {
				gcd = i;
			}
		}
		System.out.println(gcd);
	}

}
