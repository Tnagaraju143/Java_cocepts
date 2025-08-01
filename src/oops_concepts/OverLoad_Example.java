package oops_concepts;

public class OverLoad_Example extends OverLoad {
	
	@Override
	public void Testing1(int a, String name) {
		System.out.println(a);
		System.out.println(name);
			}


	public static void main(String[] args) {
		OverLoad_Example c=new OverLoad_Example ();
		c.Testing1(100, "Ram");

	}

}
