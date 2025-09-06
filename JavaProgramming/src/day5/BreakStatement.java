package day5;

public class BreakStatement {

	public static void main(String[] args) {
		
		//case-1
		for(int i=1;i<10;i++) //1 //2 //3 //4 //5 //6 //7 //8 //9 //10
		{ 
			if(i==7) 
			{
			break;
			}
			System.out.println(i); //1 //2 //3 //4 //5 //6 //7 //8 //9
		}
		
		//case-2 
//		
//		for(int j=0;j<=700;j++) {
//			if(j==89 ||j==200|| j==234) {
//				break;
//			}
//			System.out.println(j);
//		}
	}
}
