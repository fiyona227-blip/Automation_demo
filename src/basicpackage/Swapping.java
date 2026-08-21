package basicpackage;

public class Swapping {

	public static void main(String[] args) {
//Swapping numbers with variables
		int a=20,b=10;
		int temp;
		temp=a;
		a=b;
		b=temp;
		System.out.println("a:"+a);
		System.out.println("b:"+b);
		
		//Swapping numbers without variables
	int c=50,d=60;
	 c=c+d;
	 d=c-d;
	 c=c-d;
	 System.out.println("c:"+c);
	
	 System.out.println("d:"+d);
	 
	 
	}

}
