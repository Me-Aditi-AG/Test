package Prac1;
import java.util.*;
public class pattern22 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
Scanner sc= new Scanner(System.in);
int N=sc.nextInt();

int row=1;
int star=1;

while(row<=N)
{
int i=1;
while(i<=star)
{
if(i==1 || i==star)
{
System.out.print(row+" ");
}
else
{
System.out.print("0 ");
}
i++;
}

System.out.println();
row++;
star++;
}
	}

}
