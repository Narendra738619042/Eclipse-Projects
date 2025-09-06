package day11;

public class GreetingsMain {
	
	public static void main(String[] args) {
		Greetings gree = new Greetings();
		gree.m1(); //No prames no return value
		
		String s=gree.m2(); // m2 returning String type of o/p so need to create varible and it's need to stored
		System.out.println(s); //No prames , return value
		
		gree.m3("Naveen brother's");
		
		String var= gree.m4(" blood");
		System.out.println(var);
		
	}

}
