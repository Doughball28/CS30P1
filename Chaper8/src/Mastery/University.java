package Mastery;
import java.text.NumberFormat;
import java.util.Scanner;

import Mastery.Uemployee;
import Mastery.Faculty;
import Mastery.Staff;
public class University 
{

	
	public static void payUemployee(Uemployee emp, double payArg)
	{
		NumberFormat money = NumberFormat.getCurrencyInstance();
		
		double pay; 
		
		System.out.println(emp);
		
		pay=emp.pay(payArg);
		
		System.out.println(money.format(pay));
		
	}
	
	public static void main(String[] args)
	{
		Faculty emp1 = new Faculty("Ashton", "Havens", 78000);
		
		Staff emp2 = new Staff("John", "Larp", 30.0);
		
		Scanner input = new Scanner(System.in);
		
		String action;
		int empNum;
		double payArg;
		Uemployee emp = emp1;
		
		
		do
		{
			System.out.println("\n (E)mployee \\ (P)ay \\ (Q)uit");
			System.out.println("Enter Choice");
			action = input.next();
			
			if(!action.equalsIgnoreCase("Q"))
			{
				System.out.println("Enter Employeee number(1 or 2): ");
				empNum = input.nextInt();
				
				switch(empNum)
				{
				case 1: emp = emp1; break;
				case 2: emp = emp2; break;
				}
				
				if(action.equalsIgnoreCase("E"))
				{
					System.out.println(emp);
				}
				else if(action.equalsIgnoreCase("p"))
				{
					System.out.println("enter the hours for " + "Staff OR pay period for Faculty");
					
					payArg = input.nextDouble();
					
					payUemployee(emp, payArg);
				}
			}
		}while(!action.equalsIgnoreCase("Q"));
		
	}
}


