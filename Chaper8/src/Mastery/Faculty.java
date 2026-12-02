package Mastery;

import Mastery.Uemployee;

public class Faculty extends Uemployee
{
	private double yearlySalary;
	
	//Constructor
	
	public Faculty(String Fn, String Ln, double Salary)
	{
		super(Fn, Ln);
		yearlySalary = Salary;
	}
	
	public double pay(double weeks)
	{
		double payEarned;
		
		payEarned = yearlySalary/52 * weeks;
		
		return payEarned;
	}
	public String toString()
	{
		return(super.toString() + ", Faculty " + yearlySalary);
	}
}