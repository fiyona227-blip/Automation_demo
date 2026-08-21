package oops;

class Parent{
	
	public void parentMethod()
	{
		System.out.println("Parent details");
		
	}
}

class Child extends Parent{
	
	public void childMethod()
	{
		System.out.println("child details");
		
	}
}

public class InheritancePg {

	public static void main(String[] args) {
Child ob=new Child();
ob.childMethod();

	}

}
