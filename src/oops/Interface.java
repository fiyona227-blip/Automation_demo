package oops;

import java.util.Scanner;

interface Bank{
	public void accoundDetails();
	public void deposit();
	public void withdraw();
	public void balance();
	
}

class Federal implements Bank{
	int accountNum;
	int bal=100000;
	String bankName="Federal Bank";
	int withdraw;
	int dpt;
	Scanner sc=new Scanner(System.in);
	@Override
	public void accoundDetails() {
		System.out.println("Enter your account number:");
		accountNum=sc.nextInt();
		System.out.println("Account Details:" +accountNum+bankName);
		
	}
	@Override
	public void deposit() {
		System.out.println("Enter the amount to deposit:");
		dpt=sc.nextInt();
		System.out.println("Your final balance  is:"+bal);
		
		
	}
	@Override
	public void withdraw() {
System.out.println("Enter withdraw amount:");
withdraw=sc.nextInt();
bal=bal-withdraw;
System.out.println("Your final balance is:"+bal);
	}
	@Override
	public void balance() {
System.out.println("Your current balance is:"+bal);		
	}
	
	
	
	
}


public class Interface {

	public static void main(String[] args) {
		Federal ob=new Federal();
		ob.accoundDetails();
		ob.balance();
		ob.withdraw();
		ob.deposit();

	}

}
