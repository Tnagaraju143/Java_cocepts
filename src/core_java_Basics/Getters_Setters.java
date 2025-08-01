package core_java_Basics;

public class Getters_Setters {
	private int a;
	private int b;
	
public int getA() {
		return a;
	}

public void setA(int a) {
		this.a = a;
	}

public int getB() {
		return b;
	}

public void setB(int b) {
		this.b = b;
	}

public static void main(String[] args) {
	Getters_Setters s= new Getters_Setters();
		s.setA(10);
		s.setB(20);
		System.out.println(s.getA());
		System.out.println(s.getB());


	}

}
