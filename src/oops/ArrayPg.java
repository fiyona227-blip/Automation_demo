package oops;

import java.util.Scanner;

public class ArrayPg {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter array size:");
		int arraySize=sc.nextInt();
		
		
		
int[] marks=new int[arraySize];
System.out.println("Enter numbers");
for(int i=0;i<arraySize;i++)
{
	marks[i]=sc.nextInt();
	
}
for(int i=0;i<arraySize;i++)
{
	System.out.println(marks[i]);
}
	}

}
