package day5;

public class Print100Numbers {
	public static void main(String[] args) {
		
		//print the odd numbers
		//case-1:
		int i=1;
		while(i<100) {
			System.out.println(i);
			i+=2;
		}
		
		//print the even numbers
		//case-2
		int j=2;
		
		while (j<100) {
			System.out.println(j);
			j+=2;
		}
		
		//print the numbers 1,2...100
		
		int k=1;
		while(k<100) {
			System.out.println(k);
			k++;
		}
		
		//print the numbers on descending order 
		int s=100;
		while(s>0) {
			System.out.println(s);
			s--;
		}
	}

}
