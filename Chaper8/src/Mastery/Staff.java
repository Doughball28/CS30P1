package Mastery;
import Mastery.Uemployee;
public class Staff extends Uemployee
{
		private double HourlyPayRate;
		
		//constructor
		public Staff(String fn, String ln, double rate) 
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
			return(super.toString() + ", Staff " + " pay rate: " + HourlyPayRate);
		}
}
