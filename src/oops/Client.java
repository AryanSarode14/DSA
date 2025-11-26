package oops;

public class Client {
	//Case 1
	public static void main(String args[]) {
//		P obj = new P();
//		System.out.println(obj.d);
//		System.out.println(obj.d2);
//		obj.fun();
		P obj=new C();
		System.out.println(obj.d);
		System.out.println(obj.d2);
		System.out.println(((C)(obj)).d);
		obj.fun();
	}
	

}
