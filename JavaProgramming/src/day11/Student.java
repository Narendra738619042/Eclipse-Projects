package day11;

public class Student {
	
	int sid;
	String sname;
	char grade;
	
	Student(int id, String name, char gr){
		sid=id;
		sname=name;
		grade=gr;
		
	}
	
	void printstudentdata() {
		System.out.println(sid + "  " + sname + "  " + grade );
	}
	
	//creating the local variable inside the method
	
	void setStudentData(int id, String name, char gr) {
		sid=id;
		sname= name;
		grade=gr;
		
		
	
		
	}

}
