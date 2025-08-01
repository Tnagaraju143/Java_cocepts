package oops_concepts;

public class Normal_method extends Abstract_Class{
	
	
	@Override
	void method1() {
		System.out.println("unimplemented method1 exicuted");
		
	}

	@Override
	void method2() {
		System.out.println("unimplemented method2 exicuted");
		
	}


	public static void main(String[] args) {
		Normal_method  mm=new Normal_method ();
		
		mm.method1();
		mm.method2();
		mm.method3();
		mm.method4();
	}

	
}
