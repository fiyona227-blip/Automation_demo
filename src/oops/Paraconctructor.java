package oops;

public class Paraconctructor {
	 private int empId;
	String empName;
	static String companyName="Luminar";
	public Paraconctructor(int empId,String empName)
	{
		this.empId=empId;
		this.empName=empName;
	}
 public void printDetails() {
	 System.out.println("Employee Id:"+empId);
	 System.out.println("Employee Name:"+empName);
	 System.out.println("Company Name:"+companyName);
 }
 
	public static void main(String[] args) {
		
		Paraconctructor ob1=new Paraconctructor(100,"Fiyona");//constructor
		ob1.printDetails();
		
		Paraconctructor ob2=new Paraconctructor(101,"Fida");//constructor
		ob2.printDetails();
		

	}

}
