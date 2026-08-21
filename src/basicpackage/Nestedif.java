package basicpackage;

public class Nestedif {

	public static void main(String[] args) {
int age=17,weight=40;
if(age>=18)
{
	if(weight>50)
	{
		System.out.println("Eligible for donation");
	}
	else
	{
		System.out.println("Not eligible:under weight");
	}
}
else
{
	System.out.println("Not eligible:minor");
}

}

}
