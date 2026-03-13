package Prac1;
import java.util.*;
public class pattern21 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

Scanner sc= new Scanner(System.in);
int N=sc.nextInt();
int row=1;
int star=1;
int space=N+1;

while(row<=N)
{
	int i=1;
	int val=1;
	while(i<=star)
	{
	System.out.print(val+ " ");
	val++;
	i++;
	}

int j=1;
while(j<=space)
{
System.out.print("  ");
j++;
}

int k=1;
int count=row;
if(row==N)
{
k=2;
count=count-1;
}
while(k<=star)
{
System.out.print(count+" ");
count--;
k++;
}

row++;
System.out.println();
star++;
space-=2;

}

	}

}
