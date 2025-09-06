package day4;

//a>b and a<c -- a is largest
//b>c and b>a -- b is largest
//c>a and c>b -- c is largest
public class Largestof3numbers1 {

	public static void main(String[] args) {

		// case-1

		int a = 2, b = 9, c = 9;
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

	}

}
