package lec_1;
import java.util.*;
public class result {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter marks of the student : ");
		int m=sc.nextInt();
		if(m>=75)
			System.out.println("A");
		else if(m>=65&&m<75)
			System.out.println("B");
		else if(m>=55&&m<65)
			System.out.println("C");
		else if(m>=45&&m<55)
			System.out.println("Pass");
		else
			System.out.println("Fail");

	}

}
