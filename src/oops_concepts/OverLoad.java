package oops_concepts;

public class OverLoad {
	 
	
	public void Testing1(int i) {
System.out.println(i);
	}

	public void Testing1(int a, String name) {
System.out.println(a);
System.out.println(name);
	}

	public void Testing1(int i, int j) {
System.out.println(i+j);
	}

	public static void main(String[] args) {
		 OverLoad ss=new  OverLoad();
		 ss.Testing1(10);
		 ss.Testing1(10, "nagaraju");
		 ss.Testing1(15, 20);
	}

}
