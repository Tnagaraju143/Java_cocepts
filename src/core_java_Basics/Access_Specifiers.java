package core_java_Basics;

public class Access_Specifiers {

	static String name = "Naga Raju";
	private static int Age = 11;
	protected static  int Rollno = 101;
	public static int marks = 50;

	 static void Student1() {
		System.out.println(name);
		System.out.println(Age);
		System.out.println(Rollno);
		System.out.println(marks);
	}

	public static void Student2() {
		System.out.println(name);
		System.out.println(Age);
		System.out.println(Rollno);
		System.out.println(marks);
	}

	private static void Student3() {
		System.out.println(name);
		System.out.println(Age);
		System.out.println(Rollno);
		System.out.println(marks);
	}

	protected static void Student4() {
		System.out.println(name);
		System.out.println(Age);
		System.out.println(Rollno);
		System.out.println(marks);
	}

	public static void main(String[] args) {
		Access_Specifiers s = new Access_Specifiers();
		Student1();
		Student2();
		Student3();
		Student4();
	}

}
