package day8;

import java.util.Arrays;

public class PracticeMethods {
	public static void main(String[] args) {
		
		//Length()
		String str="Narendra";
		
		System.out.println("Length of the given string is: "+str + ":"+ str.length());
		
		//Concat()		
		String st1="Narendra ";
		String st2="Naveen ";
		String st3="Brothers ";
		
		System.out.println(st3.concat(st2+st1));
		System.out.println(st1.concat(st2).concat(st3));
		
		//trim() 
		String k="  Reddemma   ";
		System.out.println(k.trim());
		
		//CharAt()
		String sk="Nallaiah";
		System.out.println(sk.charAt(0));
		
		//Replace()
		String sr="kavithri";
		System.out.println(sr.replace('k','S'));
		
		//substring()		
		String sl="hFamiliy";
		System.out.println(sl.substring(1));
		
		//toUpperCase or toLowerCase		
		String so="Farmer";
		System.out.println(so.toLowerCase());
		System.out.println(so.toUpperCase());
		
		//Contains()		
		String si="Software";
		System.out.println(si.contains("S"));
		
		//split
		String su="Junior@";
		String sp[]=su.split("@");
		System.out.println(Arrays.toString(sp));
		
		//System.out.println(sp);
	}

}
