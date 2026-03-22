import java.util.Scanner;
class CAL
{ 
 public static void main(String args[])
{
 Scanner s = new Scanner(System.in);
 int num1, num2, choice, res;
 System.out.println("Enter the 1st number: ");
 num1 = s.nextInt();
 System.out.println("Enter the 2nd number: ");
 num2 = s.nextInt();
 System.out.println("Enter your choice:");
 choice = s.nextInt();
 switch (choice)
 for(;;)
{
 case 1 : 
 res = num1 + num2;
 System.out.println("The Sum of 2 numbers is : " + res);
  break;
case 2 : 
res = num1 - num2;
  System.out.println("The Difference of 2 numbers is : " + res);
  break;

}
}
}

