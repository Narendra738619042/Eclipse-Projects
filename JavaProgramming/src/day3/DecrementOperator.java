package day3;

public class DecrementOperator {
	public static void main(String[] args) {
		
		//case-1
//		int a=89;
//		System.out.println(a); // 89
//		a--; // a=a-1
//		System.out.println(a); //88
		
		//case-2
	int a=10; 
	int res = a--; // First directly assign to the variable so its print as it then increment/Decrement happened
		
	System.out.println(res);//10
	System.out.println(a); //9
	
	//case-3
	int b=233;
	int re=--b; 
	System.out.println(re); //232
	System.out.println(b); //232
	
	
	
	
	
	
	}

}
