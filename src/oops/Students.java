package oops;

public class Students {
	String stName;
	String stQualification;
	int stAge;

	public static void main(String[] args) {
		
		Students s1=new Students();
		s1.stName="Fiyona";
		s1.stQualification="BCA";
		s1.stAge=20;
		System.out.println(s1.stName);
		System.out.println(s1.stQualification);
		System.out.println(s1.stAge);
		
		Students s2=new Students();
		s2.stName="Fida";
		s2.stQualification="Nursery";
		s2.stAge=50;
		
		System.out.println(s2.stName);
		System.out.println(s2.stQualification);
		System.out.println(s2.stAge);
		
			

	}

}
