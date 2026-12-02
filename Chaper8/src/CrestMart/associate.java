package CrestMart;

public class associate extends Employee
{
	private double HourlyPayRate;
	
	//constructor
	public associate(String fn, String ln, double rate) 
	{
		super(fn, ln);
		HourlyPayRate = rate;
		
	}
	
	public double pay(double hours)
	{
		double payEarned;
		
		if(hours > 40)
		{
			payEarned = ((HourlyPayRate * 40) + (HourlyPayRate * 1.5) * (hours - 40));
		}
		else
		{
			payEarned = (HourlyPayRate * hours);
		}
		return payEarned;
	}
	public String toString()
	{
		return(super.toString() + ", Associate" + " pay rate: " + HourlyPayRate);
	}
}
