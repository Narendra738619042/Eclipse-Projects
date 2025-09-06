package day4;

//a>b and a<c -- a is largest
//b>c and b>a -- b is largest
//c>a and c>b -- c is largest
public class Largestof3Numbers {

	public static void main(String[] args) {

		// case-1

		int a = 2, b = 2, c = 1;
		if (a == b && b == c && c == a) 
		{
			System.out.println(" All three numbers are same");
		} 
		else if (a == b && a > c) 
		{
			System.out.println(" A & B are same and also bigger than C");
		} 
		else if (b == c && b > a) 
		{
			System.out.println(" B & C are same and also bigger than A");
		} 
		else if (c == a && c > b) 
		{
			System.out.println(" A & C are same and also bigger than B");
		}
		else if (a > b && a > c) 
		{
			System.out.println("A is the biggest number");
		}
		else if (b > c && b > a) 
		{
			System.out.println("B is the biggest number");
		} 
		else if (c > a && c > b) 
		{
			System.out.println("C is the biggest number");
		}

		
		
		//case-2: 
		
		int x=100,y=10,z=100;
		
		if(x==y && y==z && z==x) {
			System.out.println("all the three values are same");
		}else if(x==y && x>z) {
			System.out.println("x and y are same and also bigger then z");
		}else if(y==z && y>x)
		{
			System.out.println(" y and z are same and also bigger than x");
		}else if(z==x && z>y) {
			System.out.println(" z and x are same and also bigger than y");
		}else if(x>y && x>z) {
			System.out.println("x is biggest number");
		}else if(y>z && y>x) {
			System.out.println("y is biggest number");
		}else if(z>x && z>y) {
			System.out.println("z is biggest number");
		}
	}

}
