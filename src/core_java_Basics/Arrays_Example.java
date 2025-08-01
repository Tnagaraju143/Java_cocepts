package core_java_Basics;

public class Arrays_Example {
	
	
	public static void main(String[] args) {
		
		String[] name = new String[10];
		int[][] age= new int[3][4];
		
		age[0][0]=10;
		age[0][1]=12;
		age[0][2]=14;
		age[0][3]=16;
		
		age[1][0]=14;
		age[1][1]=16;
		age[1][2]=18;
		age[1][3]=20;
		
		age[2][0]=18;
		age[2][1]=20;
		age[2][2]=22;
		age[2][3]=24;
		
		
		
		name[0] = "raju";
		name[1] = "ramu";
		name[2] = "naga";
		name[3] = "rohit";
		name[4] = "praveen";
		name[5] = "siva";
		name[6] = "phani";
		name[7] = "raki";
		name[8] = "rajesh";
		name[9] = "lokesh";
		
		
	for(int i=0;i<name.length;i++) {
		System.out.println(name[i]);	
		
	}
		
		
		for (String names : name) {
			System.out.println(names);
		}
		
		
		for(int i=0;i<age.length;i++) {
			for(int j=0;j<age[i].length;j++) {
				System.out.println(age[i][j]);
			}
		}
		
		for(int[] ages:age) {
			for(int ele:ages) {
			System.out.println(ele);
			}
			System.out.println();
		}
	}

}
