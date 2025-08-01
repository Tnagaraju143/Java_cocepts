package core_java_Basics;

public class Even_Numbers {
	public void even() {
		for (int i = 1; i <= 10; i++) {
			if (i % 2 == 0) {
				if(i==8) {
					continue;
			
			}
				System.out.println(i);

			}
		}
	}

	public static void main(String[] args) {
		Even_Numbers s=new Even_Numbers();
		s.even();
	}

}
