package arrays;

public class TwoDimensionalArray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int StudentID[][]=new int[2][2];
		StudentID[0][0]= 10101;
		StudentID[0][1]= 10102;
		StudentID[1][0]= 10103;
		StudentID[1][1]= 10104;
		
		int size=StudentID.length;
		for(int i=0;i<size;i++) {
			for(int j=0;j<StudentID[i].length;j++) {
				System.out.println("Student ID: "+StudentID[i][j]);
			}
		}
	}

}
