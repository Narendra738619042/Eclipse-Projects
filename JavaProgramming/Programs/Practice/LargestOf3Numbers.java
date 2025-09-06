package Practice;

public class LargestOf3Numbers {
	public static void main(String[] args) {
		
		int a=1,b=2,c=2;
		
		if(a==b && b==c && c==a) {
			System.out.println("All three values are equal");
		}else if(a==b && a>c) {
			System.out.println("a & b are same and also bigger than c");
		}else if(b==c && b>a) {
			System.out.println("b & c are same and also bigger than a");
		}else if(c==a && c>b) {
			System.out.println("c & a are same and also bigger than b");
		}else if(a>b && a>c) {
			System.out.println("A is bigger");
		}else if(b>c && b>a) {
			System.out.println("B is bigger");
		}else if(c>a && c>b) {
			System.out.println("C is bigger");
		}
		
		
	}

}
