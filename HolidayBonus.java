/*
 * Class: CMSC203 
 * Instructor: Prof Khandan Monshi
 * Description: Holiday bonuses
 * Due: 12/4/2025
 * Platform/compiler: Eclipse
 * I pledge that I have completed the programming assignment independently.
*  I have not copied the code from a student or any source. 
*  I have not given my code to any student.
*  Print your Name here: Ryan Nicholas
*/

public class HolidayBonus {
	//constants to be used
	public static final double HIGH_BONUS = 5000.0;
	public static final double LOW_BONUS = 1000.0;
	public static final double OTHER_BONUS = 2000.0;
	
	public HolidayBonus()
	{
	}
	/**
	 * Calculates holiday bonuses for stores based on data
	 * 
	 * highest sales in a collumn recive high bonus
	 * lowest sales in a column recive low bonus
	 * all other positive sales recive other bonus
	 * 
	 * Negative sales are ignored
	 * @param data, a 2d ragged array of sales data
	 * @return an array of holiday bonuses
	 */
	public static double[] calculateHolidayBonus(double[][] data)
	{
		double[] bonuses = new double[data.length];
		
		//find max number of columns
		int maxCols = 0;
		for(double[] row : data)
		{
			if (row.length > maxCols)
			{
				maxCols = row.length;
			}
		}
		//process each collumn
		for (int col = 0; col < maxCols; col++)
		{
			
			int highest = TwoDimRaggedArrayUtility.getHighestInCollumnIndex(data, col);
			int lowest = TwoDimRaggedArrayUtility.getLowestInCollumnIndex(data, col);
			
		    if (highest != -1 && data[highest][col] < 0) highest = -1;
		    if (lowest != -1 && data[lowest][col] < 0) lowest = -1;
			
			//loop through every row
			for(int row = 0; row < data.length; row++)
			{
				//Skip stores that arent in this column
				if (col >= data[row].length)
				{
					continue;
				}
				//Skip negative sales
				if (data[row][col] < 0)
				{
					continue;
				}
				
				//assign the bonuses
				if(row == highest)
				{
					bonuses[row] += HIGH_BONUS;
				}
				else if(row == lowest)
				{
					bonuses[row] += LOW_BONUS;
				}
				else
				{
					bonuses[row] += OTHER_BONUS;
				}
			}
			
		}
		return bonuses;
		
		
	}

	
	/**
	 * Calculates the total holiday bonus for all stores
	 * 
	 * 
	 * @param data a 2d ragged array of sales
	 * @return the total holiday bonus for all stores
	 */
	public static double calculateTotalHolidayBonus(double [][] data)
	{
		double total = 0;
		
		double[] bonuses = calculateHolidayBonus(data);
		//add all bonuses up together
		for(double b : bonuses)
		{
			total += b;
		}
		
		return total;
	}

}
