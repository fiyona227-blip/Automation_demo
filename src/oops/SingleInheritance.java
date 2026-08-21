package oops;


class Parent1{
	public void job() {
		System.out.println("Parent job:Doctor");
		
	}
	
	public void phone()
	{
		System.out.println("Parent phone:Iphone");
		
	}
}
class Child1 extends Parent1{
	public void childJob()
	{
		System.out.println("Child job:Engineer");
		
		
	}
	
	public void childPhone()
	{
		System.out.println("Child phone:Andreoid");
		
	}
}



public class SingleInheritance {

	public static void main(String[] args) {
Child1 ob=new Child1();
ob.childJob();
ob.childPhone();
ob.job();
ob.phone();
	}

}
