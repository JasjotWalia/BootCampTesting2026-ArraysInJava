package arrays;

public class SingleDimensionArrayLoop {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int StudentID[] =new int[5];
		StudentID[0]= 10101;
		StudentID[1]= 10102;
		StudentID[2]= 10103;
		StudentID[3]= 10104;
		StudentID[4]= 10105;
		
//		for(int i=0;i<StudentID.length;i++) {
//			System.out.println("Student ID "+i+": "+StudentID[i]);
//		}
		int i=0;
		while(i<StudentID.length) {
			System.out.println("Student ID "+i+": "+StudentID[i]);
			i++;
		}
	}

}
