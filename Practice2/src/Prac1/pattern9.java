package Prac1;
import java.util.*;
public class pattern9 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

Scanner sc= new Scanner(System.in);
int N = sc.nextInt();

int row=1;
int space=N-1;
int star=N;

while(row<=2*N-1)
{
int i=1;
while(i<=space)
{
System.out.print("  ");
i++;
}

int j=1;
while(j<=star)
{
System.out.print("* ");
j++;
}

if(row<N)
{
space--;
star--;
}

else
{
space++;
star++;
}

row++;
System.out.println();
}
	}

}
