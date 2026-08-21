package oops;

public class ExceptionPg {

	public static void main(String[] args) {
 try {
		int a=10,b=0;
		int c=a/b;
 }
 
 catch(Exception e)
 {
		System.out.println(e.getMessage());
 }
 
 System.out.println("Hellow");
 
 
 try {
	 String s=null;
	 int length=s.length();
	 System.out.println(length);
 }
 catch(Exception e1)
 {
	 System.out.println("Error");
 }
 System.out.println("Hii");
	}

}
