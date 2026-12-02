package CrestMart;

public class Manager extends Employee
{
	private double yearlySalary;
	
	//Constructor
	
	public Manager (String Fn, String Ln, double Salary)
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
		return(super.toString() + ", manager " + yearlySalary);
	}
}
