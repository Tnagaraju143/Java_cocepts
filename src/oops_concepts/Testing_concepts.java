package oops_concepts;

public class Testing_concepts implements Inter {

	@Override
	public void Testing1() {
		System.out.println("Testing1 Excicuted");
	}

	@Override
	public void Testing2() {
		System.out.println("Testing2 Excicuted");
	}

	@Override
	public void Testing3() {
		System.out.println("Testing3 Excicuted");
	}

	@Override
	public void Testing4() {
		
		System.out.println("Testing4 Excicuted");
	}
	public static void main(String[] args) {
		Testing_concepts s=new Testing_concepts();
		s.Testing1();
		s.Testing2();
		s.Testing3();
		s.Testing4();
	}

	@Override
	public void Testing5() {
		
		
	}

}
