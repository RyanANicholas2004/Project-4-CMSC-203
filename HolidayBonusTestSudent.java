/*
 * Class: CMSC203 
 * Instructor: Prof Khandan Monshi
 * Description: Holiday Bonus tests
 * Due: 12/4/2025
 * Platform/compiler: Eclipse
 * I pledge that I have completed the programming assignment independently.
*  I have not copied the code from a student or any source. 
*  I have not given my code to any student.
*  Print your Name here: Ryan Nicholas
*/

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

class HolidayBonusTestSudent {
    private double[][] dataSet1 = { {7,2,9,4}, {5}, {8,1,3}, {11,6,7,2} };
    private double[][] dataSetNegatives = { {-2,5}, {3,-4}, {-1,-1} };
    //calculating bonuses
    @Test
    void testCalculateHolidayBonus_dataSet1()
    {
    	double[] bonuses = HolidayBonus.calculateHolidayBonus(dataSet1);
    	assertEquals(14000, bonuses[0]);
    	assertEquals(1000, bonuses[1]);
    	assertEquals(4000, bonuses[2]);
    	assertEquals(13000, bonuses[3]);
    }
    
    @Test
    void testCalculateHolidayBonusNegatives()
    {
    	double[] bonuses = HolidayBonus.calculateHolidayBonus(dataSetNegatives);
    	
    	assertEquals(5000, bonuses[0]);
    	assertEquals(5000, bonuses[1]);
    	assertEquals(0, bonuses[2]);
    }
    
    //calculating total for all bonuses
    @Test
    void testCalculateTotalHolidayBonus()
    {
    	double total = HolidayBonus.calculateTotalHolidayBonus(dataSet1);
    	double[] bonuses = HolidayBonus.calculateHolidayBonus(dataSet1);
    	double sum = 0;
    	for (double b : bonuses)
    	{
    		sum+= b;
    	}
    	assertEquals(sum, total);
    }
    
    @Test
    void testCalculateTotalHolidayBonusNegative()
    {
    	double total = HolidayBonus.calculateTotalHolidayBonus(dataSetNegatives);
    	double[] bonuses = HolidayBonus.calculateHolidayBonus(dataSetNegatives);
    	double sum = 0;
    	for (double b : bonuses)
    	{
    		sum+= b;
    	}
    	assertEquals(sum, total);
    }

}
