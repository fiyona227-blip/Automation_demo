package oops;

class Dog
{
	public void dogMethod()
	{
		System.out.println("Dog details");
	}
}

class Pup extends Dog

{
	public void pupMethod()
	{
		System.out.println("pup details");
		
		}
	
}

class Babpup extends Pup
{
	public void babPup()
	{
		System.out.println("Bab pup details");
		
		
	}
}



public class MultilevelInheritance {

	public static void main(String[] args) {
Babpup ob=new Babpup();
ob.babPup();
ob.pupMethod();
ob.dogMethod();

	}

}
