package day10;

public class EmployeeMain {

	public static void main(String[] args) {
		
		Employee emp1 = new Employee();
		emp1.Eid=101;
		emp1.Ename="Narendra";
		emp1.Ejob="IT";
		emp1.Esal=43783;
		emp1.display();
		
		Employee emp2 = new Employee();
		emp2.Eid=102;
		emp2.Ename="Naveen";
		emp2.Ejob="IT";
		emp2.Esal=452883;
		emp2.display();
		
		Employee emp3 = new Employee();
		emp3.Eid=103;
		emp3.Ename="Nagesh";
		emp3.Ejob="IT";
		emp3.Esal=9239783;
		emp3.display();
	}

}
