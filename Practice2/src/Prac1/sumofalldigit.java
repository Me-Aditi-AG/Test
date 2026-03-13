package Prac1;
import java.util.*;
public class sumofalldigit {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

Scanner sc= new Scanner(System.in);
int N=sc.nextInt();

int sum=0;
while(N>0)
{
int rem=N%10;
sum=sum+rem;
N=N/10;

}
System.out.println(sum);
	}

}
