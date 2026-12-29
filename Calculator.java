import java.util.Scanner;
public class Calculator{
    public static void main(String args[])
    {
        System.out.println("Let's build a calculator: ");
        System.out.println("Choose the operator you want to perform operation with: ");
        System.out.println("Type the operator among the given one to start performing the operation (+,-,/,*)");
        Scanner sc= new Scanner(System.in);
        char Symbol= sc.next().charAt(0);
        if(Symbol == '+')
        {
            System.out.println("Give the two number simultaneously whose output you want to find: ");
            float x= sc.nextFloat();
            float y= sc.nextFloat();
            System.out.println("The answer for the given operation + is "+ (x+y));
        }
        else if(Symbol == '-')
        {
            System.out.println("Give the two number simultaneously whose output you want to find: ");
            float x= sc.nextFloat();
            float y= sc.nextFloat();
            System.out.println("The answer for the given operation - is "+ (x-y));
        }
        else if(Symbol == '*')
        {
            System.out.println("Give the two number simultaneously whose output you want to find: ");
            float x= sc.nextFloat();
            float y= sc.nextFloat();
            System.out.println("The answer for the given operation * is "+ (x*y));
        }
        else if(Symbol == '/')
        {
            System.out.println("Give the two number simultaneously whose output you want to find: ");
            float x= sc.nextFloat();
            float y= sc.nextFloat();
            System.out.println("The answer for the given operation / is "+ (x/y));
        }
        else
        {
            System.out.println("The given operator by you is invalid so please try a new operator or try something else among the already given ones. ");
        }
        
        System.out.println("Thank you all for useing our program! ");
    }
}
