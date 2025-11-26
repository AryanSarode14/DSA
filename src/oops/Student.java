package oops;

public class Student {
	String name;
	int age;
	public void Intro_yourself() {
		SayMentomName();
		System.out.println("My name is "+name+" and age is "+ age);
	}
	public void SayHey(String name) {
		System.out.println(this.name+" Say Hey "+name);
	}
	public static void SayMentomName() {
//		SayHey(); this is not possible as the methid us non static
		System.out.println("Mentor name monu bhaiya");
	}
//	static {
//		System.out.println("im in a static block");
//	}
}
