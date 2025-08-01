package core_java_Basics;

public class Exception_Handling {
	static int i=10;
	static int j=0;
	
	public static void main(String[] args) {
		
		try {
			 int k=i/j;
		System.out.println(k);
		}
		
		catch(Exception e) {
			System.err.println("Error"+e.getMessage());
		}
		finally {
			System.out.println("finally block Exicuted");
		}
	}

}
