package oops;

public class StudentClient {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("Hello");
		Student s=new Student();
		System.out.println(s.name);
		System.out.println(s.age);
		s.name="Kaju";
		s.age=18;
		s.Intro_yourself();
		Student s1=new Student();
		s1.name="kamlesh";
		s1.age=16;
		s1.Intro_yourself();
		s1.SayHey("ramesh");
	}

}
