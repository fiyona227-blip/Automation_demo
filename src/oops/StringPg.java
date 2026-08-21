package oops;

public class StringPg {

	public static void main(String[] args) {
//String methods
		String s="Luminar";
		String s1="Technolab";
		String s2="luminar";
		
		
		System.out.println(s+s1);
		System.out.println(5+7+10+s+7+9+s1);
		
		//Concat()
		System.out.println(s.concat(s1));
	
	
		
		//equals() & equalIgnoreCase(0
		System.out.println(s.equals(s1));
		System.out.println(s.equals(s2));
		System.out.println(s.equalsIgnoreCase(s2));
	
	//toUppercase & toLowerCase
		System.out.println(s.toUpperCase());
		System.out.println(s.toLowerCase());
		 
		
		
		//contains()
		String a="Hello world";
		String b="world";
		System.out.println(a.contains(b));
	
		
		
		//length()
		System.out.println(b.length());
	
	
	//trim()
		System.out.println(b);
		System.out.println(b.trim());
	
	
	//replace()
		System.out.println(a.replace("Hello","Hi"));
	
	//startsWith & endsWith
		System.out.println(a.startsWith("Hello"));
		System.out.println(a.endsWith("world"));
	
		
		//toCharArray()
		String batch="Maybatch";
		System.out.println(batch);
		char c[]=batch.toCharArray();
		
		
		//for each loop for(dataType temp : arrayName){code;}
		for(char temp : c)
		{
			System.out.println(temp);
		}
	
	
		
		//split()
		String qrt="Welcome to luminar";
		String qttr[]=qrt.split(" ");
		for(String tmp1:qttr)
		{
		System.out.println(tmp1);
		}
	
	}
	

}
