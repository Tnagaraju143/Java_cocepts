package core_java_Basics;

public class Using_constructor {
	String name;
	int Rollno;
	int mark1;
	public Using_constructor(String name,int Rollno,int mark1) {
		this.name=name;
		this.Rollno=Rollno;
		this.mark1=mark1;
		System.out.println("giving the values in the feilds");
	}
	public void display() {
	System.out.println(name);
	System.out.println(Rollno);
	System.out.println(mark1);
	

	}
	

	public static void main(String[] args) {
		Using_constructor cc=new Using_constructor("Nagaraju",100,90);
		 cc.display();
		 

	}

}
