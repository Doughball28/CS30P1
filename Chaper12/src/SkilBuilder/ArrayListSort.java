package SkilBuilder;
import java.util.*;
public class ArrayListSort 
{
	public static void displayArray(ArrayList<Double> array)
	{
		for(double num: array)
		{
			System.out.println(num);
		}
	}
	
	public static void sortArrayListArray()
	{
		final int NUMOBJECTS = 10;
		ArrayList<Double> doubleArray = new ArrayList<Double>();
		
		//populate the array
		for(int i = 0; i < NUMOBJECTS; i++)
		{
			doubleArray.add(new Double(Math.random()));
		}
		System.out.println("unsorted: ");
		displayArray(doubleArray);
		
		Sorts.selectionSort(doubleArray);
		
		System.out.println("sorted: ");
		displayArray(doubleArray);
	}
	
	public static void main(String[] args)
	{
		sortArrayListArray();
	}
}
