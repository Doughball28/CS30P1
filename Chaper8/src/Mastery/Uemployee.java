package Mastery;

public abstract class Uemployee 
{
	private String firstName, lastName;
	
	//constructor method
	public Uemployee(String fn, String ln)
	{
		firstName = fn;
		lastName = ln;
	
	}
	
	public String toString()
	{
		return(firstName +" "+ lastName + " ");
	}
	
	abstract double pay(double period);
}
