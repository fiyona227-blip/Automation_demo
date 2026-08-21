package basicpackage;

public class Operators {

	public static void main(String[] args) {
 
		//Arithmetic Operators : +,-,*,/,%
		
		int a=43,b=20;
		
		System.out.println("Value of a+b="+(a+b));
		System.out.println("Value of a-b="+(a-b));
		System.out.println("Value of a*b="+(a*b));
		System.out.println("Value of a/b="+(a/b));//Quotient
		System.out.println("Value of a%b="+(a%b));//Reminder
		
		
		//Relational Operators : ==,>,>=,<,<=,!=
		
		System.out.println("Value of a==b :"+(a==b));
		System.out.println("Value of a>b :"+(a>b));
		System.out.println("Value of a>=b :"+(a>=b));
		System.out.println("Value of a<b :"+(a<b));
		System.out.println("Value of a<=b :"+(a<=b));
		System.out.println("Value of a!=b :"+(a!=b));
		
		
		//Assignment Operators : =,+=,-=,*=,/=
		System.out.println("Value of a+=b:"+(a+=b));//a=a+b a=43+20=63
		System.out.println("Value of a-=b:"+(a-=b));//a=a-b a=63-20=43
		System.out.println("Value of a*=b:"+(a*=b));//a=a*b a=43*20=860
		System.out.println("Value of a/=b:"+(a/=b));//a=a/b a=860/20=43
		
		
		
		//Logical Operators : &&,||,!
		String userName="abc";
		String passWord="abc123";
		System.out.println(userName=="abc" && passWord=="abc12");//false
		System.out.println(userName=="abc" || passWord=="abc12");//true
		System.out.println(!(userName=="abc123"));//true


		//Unary Operators : ++,--
		int d=2;
		System.out.println(d++);//post increment
		System.out.println(d);//2+1
		System.out.println(d--);//post decrement
		System.out.println(d);
		
		int e=10;
		System.out.println(++e);//pre increment
		System.out.println(--e);//pre decrement
		
		//Ternary Operators
		//variable name=condition?expression1:expression2
		int c1=10,c2=20;
		String s1=c1>c2?"c1 is greater":"c2 is greater";
		System.out.println(s1);
		
		
		
		





		

		




	}

}
