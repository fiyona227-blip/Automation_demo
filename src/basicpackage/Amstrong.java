package basicpackage;

public class Amstrong {

	public static void main(String[] args) {
int n=153;
int temp=n;
int sum=0;
int rem;
while(n>0)// 153>0 15>0 1>0
{
	rem=n%10;// 153&10=3  5  1
	sum=sum+rem*rem*rem;// 0+27=27  27+125=152   152+1=153
	n=n/10;// 153/10=15   
	
}
if(temp==sum)
{
	System.out.println("Amstrong number");
	
}
else
{
	System.out.println("Not amstrong");
}


	}

}
