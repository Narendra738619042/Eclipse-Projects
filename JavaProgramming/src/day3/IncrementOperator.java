package day3;

public class IncrementOperator {
public static void main(String[] args) {
	
	// Increment or Decrement operator
	
	//case-1
	
	int a=10;
	System.out.println(a);
	a++; // a=a+1
	System.out.println(a); //11
	
	//case-2 post Increment 
	int b=304;
	int res=b++;
	System.out.println(res); // 304 // First directly assign to the variable so its as it then increment happened
	System.out.println(b); //305
	
	//case-3
	
	int c=300;
	int rs=++c;
	System.out.println(rs); //301
	System.out.println(c);//301
}
}
