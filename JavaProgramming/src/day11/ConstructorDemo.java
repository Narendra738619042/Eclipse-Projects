package day11;

public class ConstructorDemo {
	
	//Default Constructor
	int x, y;
	ConstructorDemo(){
		x=100;
		y=200;
	}
	
	//Parameterized Constructor
	ConstructorDemo(int a, int b){
		x=a;
		y=b;
	}
	
	//Method
	void sum(){
		System.out.println(x+y);
	}
	
	public static void main(String[] args) {
		
		ConstructorDemo ct= new ConstructorDemo(); //Default Constructor
		
		ConstructorDemo ct1=new ConstructorDemo(10,20); //Paramerized Constructor
		ct.sum();
		ct1.sum();
		
		
	}

}
