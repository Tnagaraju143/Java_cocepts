package Pojo;

public class Class001{
	static int x;
	static int y;
	static int z;

	 Class001(int a, int b) {
		x = a;
		y = b;
		System.out.println(x);
		System.out.println(y);
	}

	Class001(int a, int b, int c) {
		x = a;
		y = b;
		z = c;

		System.out.println(x);
		System.out.println(y);
		System.out.println(z);

	}

	public static void main(String[] args) {
		Class001 c = new Class001(10, 15);
		Class001 cc = new Class001(5, 10, 15);

	}
}
