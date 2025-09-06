package Practice;

public class SearchElementInArray {
	
public static void main(String[] args) {
	int a[]= {10,20,30,40,50,60};
	int search_element=70;
	
	boolean status=false;
	
	for(int i=0;i<a.length;i++) {
		if(a[i]==search_element) {
			status=true;
			System.out.println("Element found");
			break;
		}
		
	}
	if(status==false) {
		System.out.println("Element not Found");
	}
	
	//practice-2:
	int c[]= {20,39,4,5,6,4,3,5,2};
	int searchElemet=897;
	
	boolean status1=false;
	for(int i=0;i<c.length;i++) {
		if(c[i]==searchElemet) {
			status1=true;
			System.out.println("ElementFound");
			break;
		}
	}
	if(status1==false) {
		System.out.println("NotFound");
	}
	
}

}
