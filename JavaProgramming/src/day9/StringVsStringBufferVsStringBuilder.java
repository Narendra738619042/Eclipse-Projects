package day9;

public class StringVsStringBufferVsStringBuilder {
public static void main(String[] args) {
	
	//String - immutable
	String s="Narendra";
	System.out.println(s); //Narendra
	s.concat("started learnig java"); // original value it cannot be change
	System.out.println(s); //Narendra
	
	//StringBuffer -mutable
	StringBuffer sb=new StringBuffer("Narendra");
	sb.append(" stareted learning youtube course in java");
	System.out.println(sb); // mutable we can change it the original value
	
	// StringBuilder - mutable 
	StringBuilder sg=new StringBuilder("Narendra");
	sg.append(" completed around core java class 9 ");
	System.out.println(sg); //mutable we can change it the original value
	
	
}
}
