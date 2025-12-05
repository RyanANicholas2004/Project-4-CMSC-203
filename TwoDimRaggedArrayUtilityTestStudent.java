
/*
 * Class: CMSC203 
 * Instructor: Prof Khandan Monshi
 * Description: Tests for array utility
 * Due: 12/4/2025
 * Platform/compiler: Eclipse
 * I pledge that I have completed the programming assignment independently.
*  I have not copied the code from a student or any source. 
*  I have not given my code to any student.
*  Print your Name here: Ryan Nicholas
*/


import static org.junit.jupiter.api.Assertions.*;

import java.io.File;
import java.io.FileNotFoundException;
import org.junit.jupiter.api.Test;

class TwoDimRaggedArrayUtilityTestStudent {
	private double[][] dataSet1 = {{1,2,3}, {4,5}, {6,7,8,9} };
    private double[][] dataSet2 = { {7,2,9,4}, {5}, {8,1,3}, {11,6,7,2} };

    
    //Read and write files test
    
    @Test
    void testReadFile_dataSet1() throws FileNotFoundException
    {
    	File file = new File("Assignment5/dataSet1.txt");
    	double[][] arr = TwoDimRaggedArrayUtility.readFile(file);
    	assertEquals(1.0, arr[0][0], 0.001);
    	assertEquals(5.0, arr[1][1], 0.001);
    }
    
    @Test
    void testWriteToFileAndRead() throws FileNotFoundException
    {
    	double[][] arr = dataSet2;
    	File outFile = new File("testOutput.txt");
    	TwoDimRaggedArrayUtility.writeToFile(arr, outFile);
    	double[][] readBack = TwoDimRaggedArrayUtility.readFile(outFile);
    	assertEquals(arr.length, readBack.length);
    	assertEquals(arr[0][2], readBack[0][2]);
    	outFile.delete();
    }
    
    //getting totals and averages
    @Test
    void testGetTotal()
    {
    	assertEquals(45.0, TwoDimRaggedArrayUtility.getTotal(dataSet1));
    	assertEquals(65.0, TwoDimRaggedArrayUtility.getTotal(dataSet2));
    }
    
    @Test
    void testGetAverage()
    {
    	assertEquals(45.0/9.0, TwoDimRaggedArrayUtility.getAverage(dataSet1), 0.001);
    	assertEquals(65.0/12, TwoDimRaggedArrayUtility.getAverage(dataSet2), 0.001);
    }
    
    //get totals for rows and collumns
    @Test
    void testGetRowTotal()
    {
    	assertEquals(9.0, TwoDimRaggedArrayUtility.getRowTotal(dataSet1, 1));
    	assertEquals(26.0, TwoDimRaggedArrayUtility.getRowTotal(dataSet2, 3));
    }
    
    @Test
    void testGetCollumnTotal()
    {
    	assertEquals(11.0, TwoDimRaggedArrayUtility.getColumnTotal(dataSet1, 0));
    	assertEquals(11.0, TwoDimRaggedArrayUtility.getColumnTotal(dataSet1, 2));
    }
    
    //get highest in row/index and lowest in row/index
    @Test
    void testGetHighestInRow()
    {
    	assertEquals(9.0, TwoDimRaggedArrayUtility.getHighestInRow(dataSet1, 2));
    	assertEquals(9.0, TwoDimRaggedArrayUtility.getHighestInRow(dataSet2, 0));
    }
    
    @Test
    void testGetHighestInRowIndex()
    {
    	assertEquals(3, TwoDimRaggedArrayUtility.getHighestInRowIndex(dataSet1, 2));
    	assertEquals(2, TwoDimRaggedArrayUtility.getHighestInRowIndex(dataSet2, 0));
    }
    
    @Test
    void testGetLowestInRow()
    {
    	assertEquals(6.0, TwoDimRaggedArrayUtility.getLowestInRow(dataSet1, 2));
    	assertEquals(2.0, TwoDimRaggedArrayUtility.getLowestInRow(dataSet2, 0));
    }
    
    @Test
    void testGetLowestInRowIndex()
    {
    	assertEquals(0, TwoDimRaggedArrayUtility.getLowestInRowIndex(dataSet1, 2));
    	assertEquals(1, TwoDimRaggedArrayUtility.getLowestInRowIndex(dataSet2, 0));
    }
    
    //lowest and highest in collumn with the index
    @Test
    void testGetHighestInCollumn()
    {
    	assertEquals(6.0, TwoDimRaggedArrayUtility.getHighestInCollumn(dataSet1, 0));
    	assertEquals(11.0, TwoDimRaggedArrayUtility.getHighestInCollumn(dataSet2, 0));
    	
    }
    
    @Test
    void testGetHighestInCollumnIndex()
    {
    	assertEquals(2, TwoDimRaggedArrayUtility.getHighestInCollumnIndex(dataSet1, 0));
    	assertEquals(3, TwoDimRaggedArrayUtility.getHighestInCollumnIndex(dataSet2, 0));
    }
    
    @Test
    void testGetLowestInCollumn()
    {
    	assertEquals(1.0, TwoDimRaggedArrayUtility.getLowestInCollumn(dataSet1, 0));
    	assertEquals(5.0, TwoDimRaggedArrayUtility.getLowestInCollumn(dataSet2, 0));
    }
    
    @Test
    void testGetLowestInCollumnIndex()
    {
    	assertEquals(0, TwoDimRaggedArrayUtility.getLowestInCollumnIndex(dataSet1, 0));
    	assertEquals(1, TwoDimRaggedArrayUtility.getLowestInCollumnIndex(dataSet2, 0));
    }
    
    //Get Highest/Lowest In array Tests
    @Test
    void testGetHighestInArray()
    {
    	assertEquals(9.0,TwoDimRaggedArrayUtility.getHighestInArray(dataSet1));
    	assertEquals(11.0,TwoDimRaggedArrayUtility.getHighestInArray(dataSet2));
    	
    }
    
    @Test
    void testGetLowestInArray()
    {
    	assertEquals(1.0, TwoDimRaggedArrayUtility.getLowestInArray(dataSet1));
    	assertEquals(1.0, TwoDimRaggedArrayUtility.getLowestInArray(dataSet2));
    }
    
    

}
