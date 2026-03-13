package Prac1;

import java.util.*;

public class pascaltriangle {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

Scanner sc= new Scanner(System.in);
int N= sc.nextInt();

int row=0;
int star=1;

while(row<N)
{
int i=0;
int val=1;
while(i<star)
{
System.out.print(val);
val= ((row-i)*val)/(i+1);                           
i++;

}

row++;
System.out.println();
star++;
}
	}

}
