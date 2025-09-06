package day11;

public class StudentMain {
	public static void main(String[] args) {
		
		
		//1. using object reference variable
//		Student st=new Student();
//		st.sid=101;
//		st.sname="Narendra";
//		st.grade='A';
		
		//2. Using method
		//st.setStudentData(100, "Starting", 'B');
		//st.printstudentdata();
		
		// 3. using constructor
		
		Student stu= new Student(101,"Mathew", 'B');
		stu.printstudentdata();
	}

}
