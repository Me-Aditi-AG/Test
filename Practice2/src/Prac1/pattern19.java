package Prac1;
import java.util.*;
public class pattern19 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

Scanner sc= new Scanner(System.in);
int N=sc.nextInt();

int row=1;
int star=1;
int space=N-1;
int val=N;

while(row<=N)
{

int i=1;
while(i<=space)
{
System.out.print("  ");
i++;
}

int j=1;
int count=val;
while(j<=star)
{
if(j==(star/2)+1)
{
System.out.print("0 ");
}
else
{
System.out.print(count+" ");	
}
if(j<=star/2)
{
count++;
}
else
{
count--;
}

j++;
}

System.out.println();
row++;
space--;
star+=2;
val--;
}


	}

}
