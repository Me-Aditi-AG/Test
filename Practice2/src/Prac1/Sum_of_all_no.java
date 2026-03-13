package Prac1;
import java.util.*;
public class Sum_of_all_no {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

Scanner sc= new Scanner(System.in);
int N=sc.nextInt();
int sum=0;
int i=1;

while(i<=N)
{
sum= sum+i;
i++;
}

System.out.println(sum);
	}

}
