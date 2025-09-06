package Practice;

public class FindingDuplicatesAnArray {
	public static void main(String[] args) {
		int a[]= {2,3,4,5,6,2,3,4};
		int num=3;
		int count=0;
		for(int i=0;i<a.length;i++) {
			if(a[i]==num) {
			count++;
			}
		}
		System.out.println("Arrays length is: " + a.length);
		System.out.println("Duplicate number of An array is: "  + count);
		
		
		//practice -2:
		
		int b[]= {366,837,393,923,023,023,638};
		int number=987;
		int count1=0;
		for(int i=0;i<b.length;i++) {
			if(b[i]==number) {
				count1++;			
				}
		}
		System.out.println("Duplicates number in array is: " + count1);
		
		
		//Pratice-3
		int c[]= {2,3,4,45,42,2,2,2,13,4,};
		int numbe=2;
		int count2=0;
		for(int i=0;i<c.length;i++) {
			if(c[i]==numbe) {
				count2++;
			}
		}
		System.out.println("Duplicates number of an array is: " + count2);
		
		
		//practice-4:
		int f[]= {74,3,2,4,5,75,3,5,6,2,5,6,7,4,7,4};
		int number1=3;
		int count3=0;
		for(int i=0;i<f.length;i++) {
			if(f[i]==number1) {
				count3++;
			}
		}
		System.out.println("Duplicates an array is: " + count3);
		
	}

}
