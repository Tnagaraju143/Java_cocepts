package core_java_Basics;

public class String_Methods {

	public static void main(String[] args) {

		String str = "          Hello World";
		String STR = "HELLO RAM";
		String st = " Good morning";

		String str2 = str.trim();

		System.out.println(str);

		System.out.println(str.length());
		System.out.println(str2);

		st = str.concat(st);
		System.out.println(st);
		char ch = str.charAt(5);
		System.out.println(ch);
		boolean f = st.contains(str);
		System.out.println(f);
		System.out.println(str.toUpperCase());
		System.out.println(STR);
		System.out.println(STR.toLowerCase());
		System.out.println(STR.equals(str));
		int no = str.indexOf('o');
		System.out.println(no);
		boolean t = str.isEmpty();
		System.out.println(t);
	}

}
